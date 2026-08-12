package com.gonnmerino.ecommerce_eav.utils;

import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

@ControllerAdvice
public class GlobalExceptionHandler {

  private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

  @ExceptionHandler(MaxUploadSizeExceededException.class)
  public ResponseEntity<String> handleMaxUpload(MaxUploadSizeExceededException ex) {
    log.error("=== MAX UPLOAD EXCEEDED ===");
    log.error("Message: {}", ex.getMessage());
    log.error("Cause: {}", ex.getCause());
    if (ex.getCause() != null) {
      log.error("Cause message: {}", ex.getCause().getMessage());
      if (ex.getCause().getCause() != null) {
        log.error("Root cause: {}", ex.getCause().getCause().getMessage());
      }
    }
    return ResponseEntity.status(413).body("too large");
  }
  @ExceptionHandler(EntityNotFoundException.class)
  public String handleEntityNotFound (EntityNotFoundException ex, Model model) {
    model.addAttribute("message", ex.getMessage());

    return "redirect:/dashboard/products/create";
  }
}
