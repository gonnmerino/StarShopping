package com.gonnmerino.ecommerce_eav.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Table(name = "Product")
public class Product extends BaseEntity {
  private String name;

  public enum PublicationStatus {
    DRAFT,
    PUBLISHED,
    DELETED,
  }

  @Column(name = "publication_status")
  @Enumerated(EnumType.STRING)
  private PublicationStatus publicationStatus = PublicationStatus.PUBLISHED;

  public Product() {
  }

  public Product(String name, String description, PublicationStatus publicationStatus) {
    this.name = name;
    this.publicationStatus = publicationStatus;
  }

  @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<ProductImage> productsImage = new HashSet<>();

  @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<ProductCategory> productsCategories = new HashSet<>();

  @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<GlobalProductAttribute> attributes = new HashSet<>();

  @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
  @OrderBy("id ASC")
  private Set<ProductVariant> variants = new HashSet<>();

  public void addAttribute(GlobalProductAttribute attribute) {
    this.attributes.add(attribute);
    attribute.setProduct(this);
  }

  public void addVariant(ProductVariant variant) {
    this.variants.add(variant);
    variant.setProduct(this);
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public PublicationStatus getPublicationStatus() {
    return publicationStatus;
  }

  public void setPublicationStatus(PublicationStatus publicationStatus) {
    this.publicationStatus = publicationStatus;
  }

  public Set<ProductImage> getProductsImage() {
    return productsImage;
  }

  public void setProductsImage(Set<ProductImage> productsImage) {
    this.productsImage = productsImage;
  }

  public Set<ProductCategory> getProductsCategories() {
    return productsCategories;
  }

  public void setProductsCategories(Set<ProductCategory> productsCategories) {
    this.productsCategories = productsCategories;
  }

  public Set<GlobalProductAttribute> getAttributes() {
    return attributes;
  }

  public void setAttributes(Set<GlobalProductAttribute> attributes) {
    this.attributes = attributes;
  }

  public Set<ProductVariant> getVariants() {
    return variants;
  }

  public void setVariants(Set<ProductVariant> variants) {
    this.variants = variants;
  }

  public String getCategoriesNames(){
    if(productsCategories == null || productsCategories.isEmpty()) {
      return "Sin categoria asignada";
    }
    System.out.println();
    return productsCategories.iterator().next().getCategory().getName();
  }

  public String getVariantsCount(){
    if(variants == null || variants.isEmpty()){
      return "Producto sin Variantes";
    }
    return String.valueOf(variants.size());
  }

  public String getProductStatusNormalize(){
    return switch(getPublicationStatus()) {
      case DRAFT -> "BORRADOR";
      case PUBLISHED -> "PUBLICADO";
      case DELETED -> "ELIMINADO";
    };
  }

}
