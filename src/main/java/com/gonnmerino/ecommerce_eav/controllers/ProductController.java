package com.gonnmerino.ecommerce_eav.controllers;

import com.gonnmerino.ecommerce_eav.dtos.*;
import com.gonnmerino.ecommerce_eav.models.Product;
import com.gonnmerino.ecommerce_eav.models.ProductVariant;
import com.gonnmerino.ecommerce_eav.repositories.AttributeRepository;
import com.gonnmerino.ecommerce_eav.repositories.CategoryRepository;
import com.gonnmerino.ecommerce_eav.repositories.ProductRepository;
import com.gonnmerino.ecommerce_eav.repositories.ProductVariantRepository;
import com.gonnmerino.ecommerce_eav.services.ProductService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/dashboard/products")
public class ProductController {

  @Autowired private CategoryRepository categoryRepository;
  @Autowired private AttributeRepository attributeRepository;
  @Autowired private ProductService productService;
  @Autowired private ProductRepository productRepository;
  @Autowired private ProductVariantRepository variantRepository;

  @GetMapping
  @Transactional(readOnly = true)
  public String index(Model model,
                      @RequestHeader(value = "HX-Request", required = false) boolean isHxRequest,
                      @RequestParam(defaultValue = "8") int size,
                      @RequestParam(defaultValue = "0") int page) {
    Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
    Page<Product> productPage = productRepository.findComplete(pageable);
    model.addAttribute("productPage", productPage);
    model.addAttribute("products", productPage.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", productPage.getTotalPages());
    if (isHxRequest) return "pages/products/index :: #products-container";
    return "pages/products/index";
  }

  @GetMapping("/{id}/delete-modal-product")
  public String getDeleteModalProduct(@PathVariable Long id, Model model) {
    model.addAttribute("product", productRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("No se encontro el producto " + id)));
    return "pages/products/index :: delete-product-modal";
  }

  @GetMapping("/{id}/delete-modal-variant")
  public String getDeleteModalVariant(@PathVariable Long id, Model model) {
    model.addAttribute("variant", variantRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("No se encontro la variante " + id)));
    return "pages/products/index :: delete-variant-modal";
  }

  @PostMapping("/delete-product/{id}/soft")
  public ResponseEntity<Void> softDeleteProduct(@PathVariable Long id) {
    productService.sendProductToTrash(id);
    HttpHeaders headers = new HttpHeaders();
    headers.add("HX-Redirect", "/dashboard/products");
    return new ResponseEntity<>(headers, HttpStatus.OK);
  }

  @PostMapping("/delete-variant/{id}/soft")
  public ResponseEntity<Void> softDeleteVariant(@PathVariable Long id) {
    productService.sendVariantToTrash(id);
    HttpHeaders headers = new HttpHeaders();
    headers.add("HX-Redirect", "/dashboard/products");
    return new ResponseEntity<>(headers, HttpStatus.OK);
  }

  @PostMapping("/upload-temp-image")
  public String uploadTempImage(
    @ModelAttribute("productForm") ProductFormDTO dto,
    @RequestParam("variantIndex") int variantIndex,
    @RequestParam("imageIndex") int imageIndex,
    Model model) {

    List<ImageFormDTO> images = dto.getVariants().get(variantIndex).getImage();
    while (images.size() <= imageIndex) images.add(new ImageFormDTO());

    MultipartFile file = images.get(imageIndex).getFile();
    if (file != null && !file.isEmpty()) {
      images.get(imageIndex).setTempUrl(productService.saveTempFile(file));
      images.get(imageIndex).setFileName(file.getOriginalFilename());
    }

    enrichAttributes(dto);
    model.addAttribute("attributes", attributeRepository.findAll());
    model.addAttribute("categories", categoryRepository.findAll());
    model.addAttribute("productForm", dto);

    if (dto.getId() != null) {
      return "pages/products/edit :: #product-edit-form";
    }
    return "pages/products/create :: #product-create-form";
  }

  @GetMapping("/create")
  public String showCreate(Model model,
                           @RequestHeader(value = "HX-Request", required = false) boolean isHxRequest) {

    ProductFormDTO dto = new ProductFormDTO();
    dto.setAttributesProduct(new ArrayList<>());

    VariantFormDTO defaultVariant = new VariantFormDTO();
    defaultVariant.setAttributesVariant(new ArrayList<>());
    defaultVariant.setImage(new ArrayList<>());
    defaultVariant.getImage().add(new ImageFormDTO());
    dto.setVariants(new ArrayList<>());
    dto.getVariants().add(defaultVariant);

    model.addAttribute("productForm", dto);
    model.addAttribute("categories", categoryRepository.findAll());
    model.addAttribute("attributes", attributeRepository.findAll());

    if (isHxRequest) return "pages/products/create :: #product-create-form";
    return "pages/products/create";
  }

  @PostMapping("/create")
  public String handleCreate(
    @ModelAttribute("productForm") ProductFormDTO dto,
    Model model, HttpServletResponse response,
    @RequestParam(value = "action", defaultValue = "save") String action,
    @RequestParam(value = "variantIndex", required = false) Integer variantIndex,
    @RequestParam(value = "attributeIndex", required = false) Integer attributeIndex,
    @RequestParam(value = "imageIndex", required = false) Integer imageIndex) {

    return handleForm(dto, model, response, action, variantIndex, attributeIndex, imageIndex,
      "pages/products/create", "#product-create-form");
  }

  @GetMapping("/{id}/edit")
  public String showEdit(@PathVariable Long id, Model model,
                         @RequestHeader(value = "HX-Request", required = false) boolean isHxRequest) {

    ProductFormDTO dto = productService.toFormDTO(id);

    enrichAttributes(dto);
    model.addAttribute("productForm", dto);
    model.addAttribute("categories", categoryRepository.findAll());
    model.addAttribute("attributes", attributeRepository.findAll());

    if (isHxRequest) return "pages/products/edit :: #product-edit-form";
    return "pages/products/edit";
  }

  @PostMapping("/{id}/edit")
  public String handleEdit(
    @PathVariable Long id,
    @ModelAttribute("productForm") ProductFormDTO dto,
    Model model, HttpServletResponse response,
    @RequestParam(value = "action", defaultValue = "save") String action,
    @RequestParam(value = "variantIndex", required = false) Integer variantIndex,
    @RequestParam(value = "attributeIndex", required = false) Integer attributeIndex,
    @RequestParam(value = "imageIndex", required = false) Integer imageIndex) {

    dto.setId(id);
    return handleForm(dto, model, response, action, variantIndex, attributeIndex, imageIndex,
      "pages/products/edit", "#product-edit-form");
  }

  private String handleForm(
    ProductFormDTO dto, Model model, HttpServletResponse response,
    String action, Integer variantIndex, Integer attributeIndex, Integer imageIndex,
    String template, String formId) {

    try {
      switch (action) {

        case "save":
          productService.saveOrEditProductFormDTO(dto);
          response.setHeader("HX-Redirect", "/dashboard/products");
          return null;

        case "addProductAttribute":
          if (dto.getAttributesProduct() == null) dto.setAttributesProduct(new ArrayList<>());
          dto.getAttributesProduct().add(new ProductAttributeFormDTO());
          break;

        case "removeProductAttribute":
          if (dto.getAttributesProduct() != null && attributeIndex != null
            && attributeIndex < dto.getAttributesProduct().size()) {
            dto.getAttributesProduct().remove((int) attributeIndex);
          }
          break;

        case "addVariant":
          if (dto.getVariants() == null) dto.setVariants(new ArrayList<>());
          VariantFormDTO newVariant = new VariantFormDTO();
          newVariant.setAttributesVariant(new ArrayList<>());
          newVariant.setImage(new ArrayList<>());
          newVariant.getImage().add(new ImageFormDTO());
          dto.getVariants().add(newVariant);
          break;

        case "removeVariant":
          if (dto.getVariants() != null && variantIndex != null
            && variantIndex < dto.getVariants().size()) {
            dto.getVariants().remove((int) variantIndex);
          }
          break;

        case "addVariantAttribute":
          if (dto.getVariants() != null && variantIndex != null
            && variantIndex < dto.getVariants().size()) {
            VariantFormDTO v = dto.getVariants().get(variantIndex);
            if (v.getAttributesVariant() == null) v.setAttributesVariant(new ArrayList<>());
            v.getAttributesVariant().add(new ProductAttributeFormDTO());
          }
          break;

        case "removeVariantAttribute":
          if (dto.getVariants() != null && variantIndex != null
            && variantIndex < dto.getVariants().size()) {
            VariantFormDTO v = dto.getVariants().get(variantIndex);
            if (v.getAttributesVariant() != null && attributeIndex != null
              && attributeIndex < v.getAttributesVariant().size()) {
              v.getAttributesVariant().remove((int) attributeIndex);
            }
          }
          break;

        case "addVariantImage":
          if (dto.getVariants() != null && variantIndex != null
            && variantIndex < dto.getVariants().size()) {
            VariantFormDTO v = dto.getVariants().get(variantIndex);
            if (v.getImage() == null) v.setImage(new ArrayList<>());
            v.getImage().add(new ImageFormDTO());
          }
          break;

        case "removeVariantImage":
          if (dto.getVariants() != null && variantIndex != null
            && variantIndex < dto.getVariants().size()) {
            VariantFormDTO v = dto.getVariants().get(variantIndex);
            if (v.getImage() != null && imageIndex != null
              && imageIndex < v.getImage().size()) {
              v.getImage().remove((int) imageIndex);
            }
          }
          break;

        case "moveImageUp":
          if (dto.getVariants() != null && variantIndex != null
            && variantIndex < dto.getVariants().size()) {
            List<ImageFormDTO> imgs = dto.getVariants().get(variantIndex).getImage();
            if (imgs != null && imageIndex != null && imageIndex > 0 && imageIndex < imgs.size()) {
              Collections.swap(imgs, imageIndex, imageIndex - 1);
            }
          }
          break;

        case "moveImageDown":
          if (dto.getVariants() != null && variantIndex != null
            && variantIndex < dto.getVariants().size()) {
            List<ImageFormDTO> imgs = dto.getVariants().get(variantIndex).getImage();
            if (imgs != null && imageIndex != null && imageIndex >= 0
              && imageIndex < imgs.size() - 1) {
              Collections.swap(imgs, imageIndex, imageIndex + 1);
            }
          }
          break;

        case "refresh":
        default:
          break;
      }
    } catch (IllegalArgumentException e) {
      model.addAttribute("errorMessage", e.getMessage());
    }

    enrichAttributes(dto);
    model.addAttribute("attributes", attributeRepository.findAll());
    model.addAttribute("categories", categoryRepository.findAll());
    model.addAttribute("productForm", dto);
    model.asMap().remove("org.springframework.validation.BindingResult.productForm");

    return template;
  }

  private void enrichAttributes(ProductFormDTO dto) {
    if (dto.getAttributesProduct() != null) {
      for (ProductAttributeFormDTO a : dto.getAttributesProduct()) {
        if (a.getAttributeId() != null) {
          attributeRepository.findById(a.getAttributeId()).ifPresent(attr -> {
            a.setKey(String.valueOf(attr.getValueType()));
            a.setAvailableOptions(attr.getOptions());
          });
        }
      }
    }
    if (dto.getVariants() != null) {
      for (VariantFormDTO v : dto.getVariants()) {
        if (v.getAttributesVariant() != null) {
          for (ProductAttributeFormDTO a : v.getAttributesVariant()) {
            if (a.getAttributeId() != null) {
              attributeRepository.findById(a.getAttributeId()).ifPresent(attr -> {
                a.setKey(String.valueOf(attr.getValueType()));
                a.setAvailableOptions(attr.getOptions());
              });
            }
          }
        }
      }
    }
  }
}