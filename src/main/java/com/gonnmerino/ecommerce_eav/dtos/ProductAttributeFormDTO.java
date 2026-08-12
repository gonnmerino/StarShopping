package com.gonnmerino.ecommerce_eav.dtos;

import com.gonnmerino.ecommerce_eav.models.AttributeOption; // O el DTO/Modelo que uses para las opciones
import java.util.List;

public class ProductAttributeFormDTO {

  private Long id;
  private Long attributeId;
  private Long attributeOptionId;
  private String valueText;
  private Double valueDecimal;
  private String unitSymbol;
  private String key;
  private List<AttributeOption> availableOptions;

  public ProductAttributeFormDTO() {}

  public String getUnitSymbol() {
    return unitSymbol;
  }

  public void setUnitSymbol(String unitSymbol) {
    this.unitSymbol = unitSymbol;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getAttributeId() {
    return attributeId;
  }

  public void setAttributeId(Long attributeId) {
    this.attributeId = attributeId;
  }

  public Long getAttributeOptionId() {
    return attributeOptionId;
  }

  public void setAttributeOptionId(Long attributeOptionId) {
    this.attributeOptionId = attributeOptionId;
  }

  public String getValueText() {
    return valueText;
  }

  public void setValueText(String valueText) {
    this.valueText = valueText;
  }

  public Double getValueDecimal() {
    return valueDecimal;
  }

  public void setValueDecimal(Double valueDecimal) {
    this.valueDecimal = valueDecimal;
  }

  public String getKey() {
    return key;
  }

  public void setKey(String key) {
    this.key = key;
  }

  public List<AttributeOption> getAvailableOptions() {
    return availableOptions;
  }

  public void setAvailableOptions(List<AttributeOption> availableOptions) {
    this.availableOptions = availableOptions;
  }
}