package com.gonnmerino.ecommerce_eav.utils;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Component
public class FileStorageManagment {

  private final Path tempPath = Paths.get("uploads/tempFiles").toAbsolutePath().normalize();
  private final Path productsPath = Paths.get("uploads/productsFiles").toAbsolutePath().normalize();
  @PostConstruct
  public void init() {
    try {
      Files.createDirectories(this.tempPath);
      Files.createDirectories(this.productsPath);
    } catch (IOException ioex) {
      throw new RuntimeException("No se pudieron crea los directorios de imagenes", ioex);
    }
  }

  public String moveTempToPermanent(String tempFileName) {
    if (tempFileName == null || tempFileName.isBlank()) {
      return null;
    }
    Path source = this.tempPath.resolve(tempFileName);
    Path target = this.productsPath.resolve(tempFileName);

    try {
      if (Files.exists(source)) {
        Files.move(source, target, StandardCopyOption.REPLACE_EXISTING);
        return "/uploads/productsFiles/" + tempFileName;
      }
      return null;
    } catch (IOException ioex) {
      throw new RuntimeException("Error al mover la imagn a productos", ioex);
    }
  }

  public String saveTempFile(MultipartFile file) throws IOException {
    String originalFilename = file.getOriginalFilename();
    String uniqueFilename = UUID.randomUUID() + "_" + (originalFilename != null ? originalFilename : "image.jpg");

    Path uploadPath = Paths.get("uploads/tempFiles").toAbsolutePath().normalize();
    if (!Files.exists(uploadPath)) {
      Files.createDirectories(uploadPath);
    }
    Path filePath = uploadPath.resolve(uniqueFilename);
    Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

    return "/uploads/tempFiles/" + uniqueFilename;
  }
  public String getExtension(String fileName) {
    if (fileName == null || !fileName.contains(".")) {

      return ".jpg";
    }
    return fileName.substring(fileName.lastIndexOf("."));
  }
}
