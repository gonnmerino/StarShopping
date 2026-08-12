package com.gonnmerino.ecommerce_eav;

import com.gonnmerino.ecommerce_eav.services.SettingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalStoreSetting {

  @Autowired
  private SettingsService settingsService;

  @ModelAttribute
  public void addStoreAttributes(Model model) {
    model.addAttribute("storeName", settingsService.get("store.name", ""));
    model.addAttribute("accentColor", settingsService.get("store.accentColor", "#F697BC"));
    model.addAttribute("themeMode", settingsService.get("store.themeMode", "DARK"));
    model.addAttribute("storeDescription", settingsService.get("store.description", "Tienda-online"));
  }
}
