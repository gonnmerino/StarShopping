package com.gonnmerino.ecommerce_eav.dtos;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class VariantFormDTO {
  private Long id;
  private String sku;
  private String variantName;
  private String variantDescription;
  private int variantStock;
  private BigDecimal variantPrice;
  private List<ProductAttributeFormDTO> attributesVariant = new ArrayList<>();
  private List<ImageFormDTO> image = new ArrayList<>();

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getSku() {
    return sku;
  }

  public void setSku(String sku) {
    this.sku = sku;
  }

  public String getVariantName() {
    return variantName;
  }

  public void setVariantName(String variantName) {
    this.variantName = variantName;
  }

  public String getVariantDescription() {
    return variantDescription;
  }

  public void setVariantDescription(String variantDescription) {
    this.variantDescription = variantDescription;
  }

  public int getVariantStock() {
    return variantStock;
  }

  public void setVariantStock(int variantStock) {
    this.variantStock = variantStock;
  }

  public BigDecimal getVariantPrice() {
    return variantPrice;
  }

  public void setVariantPrice(BigDecimal variantPrice) {
    this.variantPrice = variantPrice;
  }

  public List<ProductAttributeFormDTO> getAttributesVariant() {
    return attributesVariant;
  }

  public void setAttributesVariant(List<ProductAttributeFormDTO> attributesVariant) {
    this.attributesVariant = attributesVariant;
  }

  public List<ImageFormDTO> getImage() {
    return image;
  }

  public void setImage(List<ImageFormDTO> image) {
    this.image = image;
  }
}
