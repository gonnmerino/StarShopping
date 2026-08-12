package com.gonnmerino.ecommerce_eav.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Product_Image")
public class ProductImage extends BaseEntity {

  @Column(name = "order_image")
  private Integer orderImage;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "product_id", nullable = false)
  private Product product;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "image_id", nullable = false)
  private Image image;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "product_variant_id", nullable = false)
  private ProductVariant productVariant;

  public ProductImage() {
  }

  public ProductImage(Integer orderImage, Product product, Image image, ProductVariant productVariant) {
    this.orderImage = orderImage;
    this.product = product;
    this.image = image;
    this.productVariant = productVariant;
  }

  public Integer getOrderImage() {
    return orderImage;
  }

  public void setOrderImage(Integer orderImage) {
    this.orderImage = orderImage;
  }

  public Product getProduct() {
    return product;
  }

  public void setProduct(Product product) {
    this.product = product;
  }

  public Image getImage() {
    return image;
  }

  public void setImage(Image image) {
    this.image = image;
  }

  public ProductVariant getProductVariant() {
    return productVariant;
  }

  public void setProductVariant(ProductVariant productVariant) {
    this.productVariant = productVariant;
  }
}