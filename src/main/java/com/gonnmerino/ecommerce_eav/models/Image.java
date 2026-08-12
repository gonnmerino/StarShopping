package com.gonnmerino.ecommerce_eav.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Image")
public class Image extends BaseEntity {

  private String url;
  private String alt;
  @Column(name = "is_temp")
  private Boolean isTemp;

  @OneToMany(mappedBy = "image", cascade = CascadeType.ALL, orphanRemoval = true)
  List<ProductImage> productsImages = new ArrayList<>();

  public Image() {
  }

  public Image(String url, String alt, Boolean isTemp, List<ProductImage> productsImages) {
    this.url = url;
    this.alt = alt;
    this.isTemp = isTemp;
    this.productsImages = productsImages;
  }

  public String getUrl() {
    return url;
  }

  public void setUrl(String url) {
    this.url = url;
  }

  public String getAlt() {
    return alt;
  }

  public void setAlt(String alt) {
    this.alt = alt;
  }

  public Boolean getTemp() {
    return isTemp;
  }

  public void setTemp(Boolean temp) {
    isTemp = temp;
  }

  public List<ProductImage> getProductsImages() {
    return productsImages;
  }

  public void setProductsImages(List<ProductImage> productsImages) {
    this.productsImages = productsImages;
  }
}
