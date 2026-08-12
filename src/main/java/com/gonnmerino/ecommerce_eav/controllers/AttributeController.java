package com.gonnmerino.ecommerce_eav.controllers;

import com.gonnmerino.ecommerce_eav.dtos.AttributeFormDTO;
import com.gonnmerino.ecommerce_eav.models.Attribute;
import com.gonnmerino.ecommerce_eav.models.AttributeOption;
import com.gonnmerino.ecommerce_eav.models.Category;
import com.gonnmerino.ecommerce_eav.repositories.AttributeRepository;
import com.gonnmerino.ecommerce_eav.services.AttributeService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.stream.Collectors;

@Controller
@RequestMapping("/dashboard/characteristics")
public class AttributeController {

  @Autowired
  private AttributeService attributeService;

  @Autowired
  private AttributeRepository attributeRepository;

  @GetMapping("/{id}/delete-modal")
  public String getDeleteModal(@PathVariable Long id, Model model) {
    Attribute attribute = attributeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Caracteristica no encontrada"));
    model.addAttribute("attribute", attribute);
    return "pages/attributes/index :: delete-characteristics-modal";
  }

  @PostMapping("/{id}/delete")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    try {
      attributeService.delete(id);
    } catch (IllegalArgumentException | IllegalStateException e) {
      redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
    }
    return "redirect:/dashboard/characteristics";
  }

  @GetMapping
  public String index(Model model, @RequestHeader(value = "HX-Request", required = false) boolean isHtmx, HttpServletResponse response,
                    @RequestParam(defaultValue = "0") int page,
                    @RequestParam(defaultValue = "6") int size) {

    Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

    Page<Attribute> attributePage = attributeRepository.findAll(pageable);
    model.addAttribute("attributesPage", attributePage);
    model.addAttribute("attributes", attributePage.getContent());
    AttributeFormDTO attributeForm = new AttributeFormDTO();
    attributeForm.setType("TEXT");
    model.addAttribute("attributeForm", attributeForm);

    if (isHtmx) {
      response.setHeader("HX-Push-Url", "/dashboard/characteristics");
      return "pages/attributes/index :: main-content";
    }
    return "pages/attributes/index";
  }

  @GetMapping("/type-fields")
  public String getFieldType(@RequestParam("type") String type, Model model) {
    model.addAttribute("attributeForm", new AttributeFormDTO());
    switch (type) {
      case "DECIMAL":
        return "pages/attributes/index :: decimal-field";
      case "TEXT":
        return "pages/attributes/index :: text-field";
      case "OPTIONAL":
        return "pages/attributes/index :: optional-field";
      default:
        return "pages/attributes/index :: text-field";
    }
  }

  @PostMapping("/create")
  public String create(@Valid @ModelAttribute("attributeForm") AttributeFormDTO form, Model model,
                       @RequestHeader(value = "HX-Request", required = false) boolean isHtmx) {
    try {
      attributeService.saveOrUpdate(null, form);
      return "redirect:/dashboard/characteristics";
    } catch (Exception e) {
      model.addAttribute("attributeForm", form);
      model.addAttribute("attributes", attributeRepository.findAll());
      model.addAttribute("errorMessage", e.getMessage());

      if (isHtmx) {
        return "pages/attributes/index :: main-content";
      }
      return "pages/attributes/index";
    }
  }

  @GetMapping("/{id}/edit")
  public String editView(@PathVariable("id") Long id, Model model, @RequestHeader(value = "HX-Request", required = false) boolean isHtmx, HttpServletResponse response) {
    Attribute attribute = attributeRepository.findById(id).orElseThrow(() -> new RuntimeException("Atributo no encontrado"));

    AttributeFormDTO form = new AttributeFormDTO();
    form.setName(attribute.getName());
    form.setType(attribute.getValueType().name());
    form.setUnitSymbol(attribute.getUnitSymbol());

    if (attribute.getOptions() != null && !attribute.getOptions().isEmpty()) {
      String rawOptions = attribute.getOptions().stream()
        .map(AttributeOption::getName)
        .collect(Collectors.joining(", "));
      form.setRawData(rawOptions);
    }

    model.addAttribute("attributeId", id);
    model.addAttribute("attributeForm", form);

    if (isHtmx) {
      response.setHeader("HX-Push-Url", "/dashboard/characteristics/" + id + "/edit");
      return "pages/attributes/edit :: main-content";
    }
    return "pages/attributes/edit";
  }

  @PostMapping("/{id}/edit")
  public String update(@PathVariable("id") Long id, @ModelAttribute("attributeForm") AttributeFormDTO form, Model model, @RequestHeader(value = "HX-Request", required = false) boolean isHtmx) {
    try {
      attributeService.saveOrUpdate(id, form);
      return "redirect:/dashboard/characteristics";
    } catch (Exception e) {
      model.addAttribute("attributeId", id);
      model.addAttribute("attributeForm", form);
      model.addAttribute("errorMessage", e.getMessage());

      if (isHtmx) {
        return "pages/attributes/edit :: main-content";
      }
      return "pages/attributes/edit";
    }
  }
}