package com.gonnmerino.ecommerce_eav.models;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("VARIANT")
public class VariantAttribute extends ProductAttribute{

  public VariantAttribute() {
    super();
  }

  public VariantAttribute(BigDecimal valueDecimal, String valueText, AttributeOption attributeOption, Attribute attribute, ProductVariant productVariant) {
    super(valueDecimal, valueText, attributeOption, attribute, productVariant, null);
    setProductVariant(productVariant);
  }
}
