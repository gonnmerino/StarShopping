package com.gonnmerino.ecommerce_eav.services;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.io.*;
import java.util.Properties;

@Service
public class SettingsService {
  private static final String FILE_PATH = "config/store.properties";
  private static final Logger log = LoggerFactory.getLogger(SettingsService.class);
  private final Properties props = new Properties();

  @PostConstruct
  public void init() {
    File file = new File(FILE_PATH);
    if (file.exists()) {
      try (InputStream in = new FileInputStream(file)) {
        props.load(in);
      } catch (IOException ignored) {
      }
    }
  }
  public String get(String key, String defaultValue) {

    return props.getProperty(key, defaultValue);
  }
  public synchronized void save(String storeName, String storeDescription, String accentColor, String themeMode) {
    props.setProperty("store.name", storeName);
    props.setProperty("store.description", storeDescription);
    props.setProperty("store.accentColor", accentColor);
    props.setProperty("store.themeMode", themeMode);

    File file = new File(FILE_PATH);
    if (file.getParentFile() != null) file.getParentFile().mkdirs();


    try (OutputStream out = new FileOutputStream(file)) {
      props.store(out, "Configuracion de la tienda");

    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}