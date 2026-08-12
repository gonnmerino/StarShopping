package com.gonnmerino.ecommerce_eav.models;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Category")
public class Category extends BaseEntity {

  private String name;

  @ManyToOne(fetch=FetchType.LAZY)
  @JoinColumn(name="parent_cat")
  @OnDelete(action = OnDeleteAction.CASCADE)
  private Category parentCat;

  @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<ProductCategory> productsCategories = new ArrayList<>();

  public Category() {
  }

  public Category(String name, Category parentCat) {
    this.name = name;
    this.parentCat = parentCat;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Category getParent() {
    return parentCat;
  }

  public void setParent(Category parent) {
    this.parentCat = parent;
  }

  public List<ProductCategory> getProductsCategories() {
    return productsCategories;
  }

  public void setProductsCategories(List<ProductCategory> productsCategories) {
    this.productsCategories = productsCategories;
  }
}
