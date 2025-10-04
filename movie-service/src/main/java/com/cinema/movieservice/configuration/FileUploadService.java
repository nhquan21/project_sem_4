package com.cinema.movieservice.configuration;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileUploadService {
    private final Path fileUploadLocation;
    FileStorageProperties fileStorageProperties;
    public FileUploadService(FileStorageProperties fileStorageProperties) {
        this.fileStorageProperties=fileStorageProperties;
        this.fileUploadLocation= Paths.get(fileStorageProperties.getUploadDir()).toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.fileUploadLocation);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public  String uploadFile(MultipartFile file) {
        String fileName= StringUtils.cleanPath(file.getOriginalFilename());
        if(fileName.contains("..")) {
            throw new RuntimeException("Sai đường dẫn");
        }
        Path targetLocation=this.fileUploadLocation.resolve(fileName);
        try {
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return fileName;
    }


    public Resource load(String filename) {
        try {
            Path file = Paths.get(fileStorageProperties.getUploadDir()).resolve(filename);
            Resource resource = new UrlResource(file.toUri());

            if (resource.exists() || resource.isReadable()) {
                return resource;
            } else {
                throw new RuntimeException("Could not read the file!");
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException("Error: " + e.getMessage());
        }
    }
}
