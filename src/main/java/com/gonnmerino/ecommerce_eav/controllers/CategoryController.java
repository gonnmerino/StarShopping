package com.gonnmerino.ecommerce_eav.controllers;

import com.gonnmerino.ecommerce_eav.dtos.AttributeFormDTO;
import com.gonnmerino.ecommerce_eav.dtos.CategoryFormDTO;
import com.gonnmerino.ecommerce_eav.models.Attribute;
import com.gonnmerino.ecommerce_eav.models.Category;
import com.gonnmerino.ecommerce_eav.repositories.CategoryRepository;
import com.gonnmerino.ecommerce_eav.services.CategoryService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/dashboard/categories")
public class CategoryController {

  @Autowired
  private CategoryRepository categoryRepository;

  @Autowired
  private CategoryService categoryService;

  @GetMapping("/{id}/edit")
  public String editView(@PathVariable("id") Long id, Model model, @RequestHeader(value = "HX-Request", required = false) boolean isHtmx, HttpServletResponse response) {
    Category category = categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Categoria no encontrada"));

    CategoryFormDTO categoryForm = new CategoryFormDTO();
    categoryForm.setName(category.getName());

    model.addAttribute("categoryId", id);
    model.addAttribute("categoryForm", categoryForm);
    if (isHtmx) {
      response.setHeader("HX-Push-Url", "/dashboard/categories/" + id + "/edit");
      return "pages/categories/edit :: main-content";
    }
    return "pages/categories/edit";
  }

  @PostMapping("/{id}/edit")
  public String update(@PathVariable("id") Long id, @ModelAttribute("categoryForm") CategoryFormDTO categoryForm, Model model, @RequestHeader(value = "HX-Request", required = false) boolean isHtmx) {
    try {
      categoryService.edit(id, categoryForm);
      return "redirect:/dashboard/categories";
    } catch (Exception e) {
      model.addAttribute("categoryId", id);
      model.addAttribute("categoryForm", categoryForm);
      model.addAttribute("errorMessage", e.getMessage());

      if (isHtmx) {
        return "pages/categories/edit :: main-content";
      }
      return "pages/categories/edit";
    }
  }

  @GetMapping("/{id}/delete-modal")
  public String getDeleteModal(@PathVariable Long id, Model model) {
    Category category = categoryRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Categoria no encontrada"));
    model.addAttribute("category", category);
    return "pages/categories/index :: delete-category-modal";
  }

  @GetMapping
  public String index(Model model, @RequestHeader(value = "HX-Request", required = false) boolean isHxRequest,
                      @RequestParam(defaultValue = "0") int page,
                      @RequestParam(defaultValue = "8") int size) {
    Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

    Page<Category> categoriesPage = categoryRepository.findAll(pageable);
    model.addAttribute("categoriesPage", categoriesPage);
    model.addAttribute("categories", categoriesPage.getContent());
    if (!model.containsAttribute("categoryForm")) {
      model.addAttribute("categoryForm", new CategoryFormDTO());
    }
    if (isHxRequest) {
      return "pages/categories/index :: main-content";
    }
    return "pages/categories/index";
  }

  @PostMapping("/create")
  public String createCategory(@ModelAttribute CategoryFormDTO categoryForm, RedirectAttributes redirectAttributes, Model model) {
    try {
      categoryService.save(categoryForm);
      return "redirect:/dashboard/categories";
    } catch (IllegalArgumentException e) {
      model.addAttribute("errorMessage", e.getMessage());
      model.addAttribute("categoryForm", categoryForm);
      model.addAttribute("categories", categoryRepository.findAll());
      return "pages/categories/index";
    }
  }
  @PostMapping("/{id}/delete")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    try {
      categoryService.delete(id);
    } catch (IllegalArgumentException | IllegalStateException e) {
      redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
    }
    return "redirect:/dashboard/categories";
  }
}