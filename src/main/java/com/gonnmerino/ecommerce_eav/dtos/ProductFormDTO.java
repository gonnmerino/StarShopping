package com.gonnmerino.ecommerce_eav.dtos;

import com.gonnmerino.ecommerce_eav.models.Category;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

public class ProductFormDTO {
  private Long id;
  private String name;
  private Long categoryId;
  private List<ProductAttributeFormDTO> attributesProduct = new ArrayList<>();
  private List<String> availableOptions = new ArrayList<>();
  private List<VariantFormDTO> variants = new ArrayList<>();

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public List<String> getAvailableOptions() {
    return availableOptions;
  }

  public void setAvailableOptions(List<String> availableOptions) {
    this.availableOptions = availableOptions;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Long getCategoryId() {
    return categoryId;
  }

  public void setCategoryId(Long categoryId) {
    this.categoryId = categoryId;
  }

  public List<ProductAttributeFormDTO> getAttributesProduct() {
    return attributesProduct;
  }

  public void setAttributesProduct(List<ProductAttributeFormDTO> attributesProduct) {
    this.attributesProduct = attributesProduct;
  }

  public List<VariantFormDTO> getVariants() {
    return variants;
  }

  public void setVariants(List<VariantFormDTO> variants) {
    this.variants = variants;
  }

}
