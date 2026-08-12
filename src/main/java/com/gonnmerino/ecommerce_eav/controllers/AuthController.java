package com.gonnmerino.ecommerce_eav.controllers;

import com.gonnmerino.ecommerce_eav.dtos.RegisterUserDTO;
import com.gonnmerino.ecommerce_eav.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

  @Autowired
  private UserService userService;

  @GetMapping("/login")
  public String login(@RequestParam(value = "error", required = false) String error,
                      @RequestParam(value = "logout", required = false) String logout,
                      Model model) {
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    System.out.println(encoder.encode("admin123"));
    if (error != null) {
      model.addAttribute("errorMessage", "Email o contraseña incorrectas.");
    }
    if (logout != null) {
      model.addAttribute("successMessage", "Sesión cerrada correctamente.");
    }
    return "login";
  }

  @GetMapping("/register")
  public String showRegisterForm(Model model) {
    model.addAttribute("user", new RegisterUserDTO());
    return "register";
  }

  @PostMapping("/register")
  public String processRegister(@ModelAttribute("user") RegisterUserDTO dto,
                                RedirectAttributes redirectAttributes,
                                Model model) {
    try {
      userService.registerUser(dto);
      redirectAttributes.addFlashAttribute("successMessage", "¡Cuenta registrada con éxito! Ya podés iniciar sesión.");
      return "redirect:/login";
    } catch (IllegalArgumentException e) {
      model.addAttribute("errorMessage", e.getMessage());
      return "register";
    } catch (Exception e) {
      model.addAttribute("errorMessage", "Ocurrió un error inesperado al registrar el usuario.");
      return "register";
    }
  }
}