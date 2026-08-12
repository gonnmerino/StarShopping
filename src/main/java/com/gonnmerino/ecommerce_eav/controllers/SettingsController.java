package com.gonnmerino.ecommerce_eav.controllers;

import com.gonnmerino.ecommerce_eav.services.SettingsService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dashboard/settings")
public class SettingsController {

  @Autowired
  private SettingsService settingsService;

  @GetMapping
  public String index(Model model, @RequestHeader(value = "HX-Request", required = false) boolean isHxRequest) {
    model.addAttribute("storeName", settingsService.get("store.name", "StarShopping2"));
    model.addAttribute("storeDescription", settingsService.get("store.description", "Tienda-online"));
    model.addAttribute("accentColor", settingsService.get("store.accentColor", "#F697BC"));
    model.addAttribute("themeMode", settingsService.get("store.themeMode", "DARK"));
    if (isHxRequest) {
      return "settings :: main-content";
    }
    return "settings";
  }
  @PostMapping
  public String save(@RequestParam String storeName,
                     @RequestParam String storeDescription,
                     @RequestParam String accentColor,
                     @RequestParam String themeMode,org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes,HttpServletResponse response  ) {
    if (storeName == null || storeName.isBlank()) {
      redirectAttributes.addFlashAttribute("errorMessage", "Debes asignarle un nombre");
    } else {
      settingsService.save(storeName, storeDescription, accentColor, themeMode);
      redirectAttributes.addFlashAttribute(
        "successMessage",
        "Configuración guardada con éxito!"
      );
    }
    response.setHeader("HX-Redirect", "/dashboard/settings");

    return null;
  }
}