package com.gonnmerino.ecommerce_eav.models;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("GLOBAL")
public class GlobalProductAttribute extends ProductAttribute{

  public GlobalProductAttribute() {
    super();
  }

  public GlobalProductAttribute(BigDecimal valueDecimal, String valueText, AttributeOption attributeOption, Attribute attribute, Product product) {
    super(valueDecimal, valueText, attributeOption, attribute, null, product);
    setProduct(product);
  }
}
