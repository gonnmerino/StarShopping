package com.gonnmerino.ecommerce_eav.controllers;

import com.gonnmerino.ecommerce_eav.models.Attribute;
import com.gonnmerino.ecommerce_eav.models.Product;
import com.gonnmerino.ecommerce_eav.models.ProductVariant;
import com.gonnmerino.ecommerce_eav.repositories.AttributeRepository;
import com.gonnmerino.ecommerce_eav.repositories.ProductRepository;
import com.gonnmerino.ecommerce_eav.repositories.ProductVariantRepository;
import com.gonnmerino.ecommerce_eav.services.ProductService;
import com.gonnmerino.ecommerce_eav.services.StorefrontService;
import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping
public class StorefrontController {

  @Autowired
  private StorefrontService storefrontService;

  @Autowired
  private ProductVariantRepository productVariantRepository;

  @Autowired
  private AttributeRepository attributeRepository;
  @GetMapping("/")
  @Transactional(readOnly = true)
  public String index(@RequestParam(name = "page", defaultValue = "0") int page,
                      @RequestParam(name = "attributeOptions", required = false) List<Long> attributeOptions,
                      @RequestParam Map<String, String> allParams,Model model) {

    Pageable pageable = PageRequest.of(page, 12);

    Page<ProductVariant> variantsPage = storefrontService.findFilteredVariants(allParams, attributeOptions, pageable);

    variantsPage.getContent().forEach(variant -> {
      if (variant.getProductsImages() != null) {
        Hibernate.initialize(variant.getProductsImages());
        variant.getProductsImages().forEach(pImg -> {
          if (pImg.getImage() != null) {
            Hibernate.initialize(pImg.getImage());
          }
        });
      }
      if (variant.getProduct() != null) {
        Hibernate.initialize(variant.getProduct());
      }
    });

    List<Attribute> attributes = attributeRepository.findAll();
    model.addAttribute("variantsPage", variantsPage);
    model.addAttribute("variants", variantsPage.getContent());
    model.addAttribute("attributes", attributes);

    return "pages/home";
  }

  @GetMapping("/search")
  public String search() {
    return "pages/search";
  }
}
