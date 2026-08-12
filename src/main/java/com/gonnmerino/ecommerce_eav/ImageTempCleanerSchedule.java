package com.gonnmerino.ecommerce_eav;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

@Component
public class ImageTempCleanerSchedule {

  @Scheduled(fixedDelay = 1, timeUnit = TimeUnit.DAYS)
  public void deleteTempImage(){
    System.out.println("TAREA");
    Path folder = Paths.get("uploads/tempFiles/");

    try (Stream<Path> stream = Files.list(folder)) {
      stream.filter(Files::isRegularFile)
        .forEach(file -> {
          try {
            BasicFileAttributes attrs = Files.readAttributes(file, BasicFileAttributes.class);
            ZonedDateTime dateUpload = attrs.creationTime().toInstant().atZone(ZoneId.systemDefault());


            ZonedDateTime countToRemove = ZonedDateTime.now().minusDays(1);
            if(dateUpload.isBefore(countToRemove)) {
              Files.deleteIfExists(file);
              System.out.println("LISTO");
            }

            System.out.println("fole: " + file.getFileName() + " upload date: " + dateUpload);

          } catch (IOException ioex) {
            System.out.println(ioex);
          }
        });
    } catch (IOException ioex) {
      System.out.println( ioex);
    }
  }
}
