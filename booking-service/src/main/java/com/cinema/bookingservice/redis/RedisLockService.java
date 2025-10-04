package com.cinema.bookingservice.redis;

import lombok.RequiredArgsConstructor;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class RedisLockService {
    private final RedissonClient redissonClient;

    public boolean tryLockSeats(Long showtimeId, List<Long> seatIds, Duration ttl) {
        List<RLock> acquired = new ArrayList<>();
        for (Long seatId : seatIds) {
            String lockName = lockName(showtimeId, seatId);
            RLock lock = redissonClient.getLock(lockName);
            try {
                boolean ok = lock.tryLock(0, ttl.toMillis(), TimeUnit.MILLISECONDS);
                if (!ok) {
                    acquired.forEach(l -> { if (l.isHeldByCurrentThread()) l.unlock();});
                    return false;
                } else {
                    acquired.add(lock);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                acquired.forEach(l -> { if (l.isHeldByCurrentThread()) l.unlock();});
                return false;
            }
        }
        return true;
    }

    public void unlockSeats(Long showtimeId, List<Long> seatIds) {
        for (Long seatId : seatIds) {
            String name = lockName(showtimeId, seatId);
            var lock = redissonClient.getLock(name);
            try { if (lock.isHeldByCurrentThread()) lock.unlock(); } catch (Exception ignored) {}
        }
    }

    private String lockName(Long showtimeId, Long seatId) {
        return String.format("lock:showtime:%d:seat:%d", showtimeId, seatId);
    }
}
