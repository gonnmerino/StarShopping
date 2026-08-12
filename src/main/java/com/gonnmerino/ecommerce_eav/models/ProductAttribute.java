package com.gonnmerino.ecommerce_eav.models;

import java.math.BigDecimal;

import jakarta.persistence.*;
import org.hibernate.annotations.DiscriminatorFormula;

@Entity
@Table(name = "Product_Attribute")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorFormula("CASE WHEN product_id IS NOT NULL THEN 'GLOBAL' ELSE 'VARIANT' END")
public class ProductAttribute extends BaseEntity {

  @Column(name = "value_decimal")
  private BigDecimal valueDecimal;
  @Column(name = "value_text")
  private String valueText;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "attribute_option_id", nullable = true)
  private AttributeOption attributeOption;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "attribute_id", nullable = false)
  private Attribute attribute;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "product_variant_id", nullable = true)
  private ProductVariant productVariant;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "product_id", nullable = true)
  private Product product;

  public ProductAttribute() {
  }

  public ProductAttribute(BigDecimal valueDecimal, String valueText, AttributeOption attributeOption, Attribute attribute, ProductVariant productVariant, Product product) {
    this.valueDecimal = valueDecimal;
    this.valueText = valueText;
    this.attributeOption = attributeOption;
    this.attribute = attribute;
    this.product = product;
    this.productVariant = productVariant;
  }

  public BigDecimal getValueDecimal() {
    return valueDecimal;
  }

  public void setValueDecimal(BigDecimal valueDecimal) {
    this.valueDecimal = valueDecimal;
  }

  public String getValueText() {
    return valueText;
  }

  public void setValueText(String valueText) {
    this.valueText = valueText;
  }

  public AttributeOption getAttributeOption() {
    return attributeOption;
  }

  public void setAttributeOption(AttributeOption attributeOption) {
    this.attributeOption = attributeOption;
  }

  public Attribute getAttribute() {
    return attribute;
  }

  public void setAttribute(Attribute attribute) {
    this.attribute = attribute;
  }

  public ProductVariant getProductVariant() {
    return productVariant;
  }

  public void setProductVariant(ProductVariant productVariant) {
    this.productVariant = productVariant;
  }

  public Product getProduct() {
    return product;
  }

  public void setProduct(Product product) {
    this.product = product;
  }

  public String getFormattedValue() {
    if (attributeOption != null) {
      return attributeOption.getName();
    }
    if (valueText != null && !valueText.isBlank()) {
      return valueText;
    }
    if (valueDecimal != null) {
      String unit = (attribute != null && attribute.getUnitSymbol() != null) ? " " + attribute.getUnitSymbol() : "";
      return valueDecimal.stripTrailingZeros().toPlainString() + unit;
    }
    return "";
  }
}
