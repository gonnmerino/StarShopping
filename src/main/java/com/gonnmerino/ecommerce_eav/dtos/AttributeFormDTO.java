package com.gonnmerino.ecommerce_eav.dtos;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AttributeFormDTO {
  private Long id;
  private String name;
  private String type;
  private String unitSymbol;
  private String rawData;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public String getUnitSymbol() {
    return unitSymbol;
  }

  public void setUnitSymbol(String unitSymbol) {
    this.unitSymbol = unitSymbol;
  }

  public String getRawData() {
    return rawData;
  }

  public void setRawData(String rawData) {
    this.rawData = rawData;
  }
}
