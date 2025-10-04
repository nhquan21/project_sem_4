package com.cinema.apigateway.configuration;

import com.cinema.apigateway.user.UserRequest;
import com.cinema.apigateway.user.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import org.springframework.http.server.reactive.ServerHttpRequest;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class KeycloakUserSyncFilter implements WebFilter {

    @Autowired
    private UserService userService;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        return exchange.getPrincipal()
                .cast(JwtAuthenticationToken.class)
                .flatMap(jwtAuth -> {
                    Jwt jwt = jwtAuth.getToken();

                    String userId = jwt.getClaimAsString("sub");
                    String email = jwt.getClaimAsString("email");
                    String firstName = jwt.getClaimAsString("given_name");
                    String lastName = jwt.getClaimAsString("family_name");

                    // Tạo UserRequest bằng constructor record
                    UserRequest registerRequest = new UserRequest(
                            firstName,
                            lastName,
                            email,
                            "admin" // placeholder password
                    );

                    return userService.validateUser(userId)
                            .flatMap(exist -> {
                                if (!exist) {
                                    return userService.registerUser(registerRequest)
                                            .doOnSuccess(v -> log.info("Registered new user: {}", userId));
                                } else {
                                    log.info("User {} already exists, skipping sync.", userId);
                                    return Mono.empty();
                                }
                            })
                            .then(Mono.defer(() -> {
                                // inject thêm X-User-ID để các service downstream sử dụng
                                ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                                        .header("X-User-ID", userId)
                                        .build();
                                return chain.filter(exchange.mutate().request(mutatedRequest).build());
                            }));
                })
                .switchIfEmpty(chain.filter(exchange)); // nếu không có Authentication thì bỏ qua
    }
}
