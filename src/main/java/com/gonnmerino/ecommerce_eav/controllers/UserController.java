package com.gonnmerino.ecommerce_eav.controllers;

import com.gonnmerino.ecommerce_eav.dtos.UserFormDTO;
import com.gonnmerino.ecommerce_eav.models.Category;
import com.gonnmerino.ecommerce_eav.models.Role;
import com.gonnmerino.ecommerce_eav.models.User;
import com.gonnmerino.ecommerce_eav.models.UserRole;
import com.gonnmerino.ecommerce_eav.repositories.RoleRepository;
import com.gonnmerino.ecommerce_eav.repositories.UserRepository;
import com.gonnmerino.ecommerce_eav.services.UserService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/dashboard/users")
public class UserController {

  @Autowired
  private UserRepository userRepository;
  @Autowired
  private UserService userService;
  @Autowired
  private RoleRepository roleRepository;

  @GetMapping
  public String index(Model model, @RequestParam(defaultValue = "0") int page, @RequestHeader(value = "HX-Request", required = false) boolean isHxRequest){
    Page<UserFormDTO> usersPage = userService.getPaginatedUserDtos(PageRequest.of(page, 10));

    model.addAttribute("usersPage", usersPage);
    model.addAttribute("users", usersPage.getContent());
    if (isHxRequest) {
      return "pages/users/index :: main-content";
    }
    return "pages/users/index";
  }

  @GetMapping("/{id}/delete-modal")
  public String getDeleteModal(@PathVariable Long id, Model model) {
    User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));
    model.addAttribute("user", user);
    return "pages/users/index :: delete-user-modal";
  }

  @PostMapping("/{id}/delete")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    try {
      userService.delete(id);
    } catch (IllegalArgumentException | IllegalStateException e) {
      redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
    }
    return "redirect:/dashboard/users";
  }

  @GetMapping("/{id}/toggle-status-modal")
  public String getToggleModal(@PathVariable Long id, Model model) {
    User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));
    model.addAttribute("user", user);
    return "pages/users/index :: toggle-active-user-modal";
  }

  @PostMapping("/{id}/toggle-status")
  public String toggle(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    try {
      userService.toggleActive(id);
    } catch (IllegalArgumentException | IllegalStateException e) {
      redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
    }
    return "redirect:/dashboard/users";
  }

  @GetMapping("/{id}/edit")
  public String getEditForm(@PathVariable Long id, Model model, @RequestHeader(value = "HX-Request", required = false) boolean isHxRequest) {
    UserFormDTO userDto = userService.getUserDtoById(id);
    model.addAttribute("user", userDto);
    if (isHxRequest) {
      return "pages/users/edit :: main-content";
    }

    return "pages/users/edit";
  }

  @PostMapping("/{id}/edit")
  public String updateRole(@PathVariable Long id, @RequestParam String role, RedirectAttributes redirectAttributes, @RequestHeader(value = "HX-Request", required = false) boolean isHxRequest,Model model) {
    try {
      userService.updateUserRole(id, role);
    } catch (IllegalArgumentException | IllegalStateException e) {
      redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
    }

    if (isHxRequest) {
      Page<UserFormDTO> usersPage = userService.getPaginatedUserDtos(PageRequest.of(0, 10));
      model.addAttribute("usersPage", usersPage);
      model.addAttribute("users", usersPage.getContent());
      return "pages/users/index :: main-content";
    }

    return "redirect:/dashboard/users";
  }
}
