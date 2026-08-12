package com.gonnmerino.ecommerce_eav.dtos;

import java.math.BigDecimal;

public class VariantEditDTO {
  private Long id;
  private String name;
  private BigDecimal price;
  private Integer stock;
  private String sku;

  public VariantEditDTO() {
  }

  public VariantEditDTO(Long id, String name, BigDecimal price, Integer stock, String sku) {
    this.id = id;
    this.name = name;
    this.price = price;
    this.stock = stock;
    this.sku = sku;
  }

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

  public BigDecimal getPrice() {
    return price;
  }

  public void setPrice(BigDecimal price) {
    this.price = price;
  }

  public Integer getStock() {
    return stock;
  }

  public void setStock(Integer stock) {
    this.stock = stock;
  }

  public String getSku() {
    return sku;
  }

  public void setSku(String sku) {
    this.sku = sku;
  }
}
