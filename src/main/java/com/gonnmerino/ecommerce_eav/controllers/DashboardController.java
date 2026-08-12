package com.gonnmerino.ecommerce_eav.controllers;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/dashboard")
//@PreAuthorize("hasRole('ADMIN')") para proteger urtas especificas
public class DashboardController {


  @GetMapping
  public String index(@AuthenticationPrincipal UserDetails userDetails, Model model, @RequestHeader(value = "HX-Request", required = false) boolean isHxRequest) {
    if(userDetails != null) {
      model.addAttribute("currentUserEmail", userDetails.getUsername());
      model.addAttribute("userAuthorities", userDetails.getAuthorities());
    }

    if (isHxRequest) {
      return "pages/resume/index";
    }
    return "pages/resume/index";
  }
}
