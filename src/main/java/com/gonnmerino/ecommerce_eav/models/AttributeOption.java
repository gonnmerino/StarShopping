package com.gonnmerino.ecommerce_eav.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "AttributeOption")
public class AttributeOption extends BaseEntity {

  private String name;

  @Column(name = "quick_sort")
  private Integer quickSort;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "attribute_id", nullable = false)
  private Attribute attribute;

  @OneToMany(mappedBy = "attributeOption", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<ProductAttribute> productsAttributes = new ArrayList<>();

  public AttributeOption() {
  }

  public AttributeOption(String name, Integer quickSort, Attribute attribute) {
    this.name = name;
    this.quickSort = quickSort;
    this.attribute = attribute;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Integer getQuickSort() {
    return quickSort;
  }

  public void setQuickSort(Integer quickSort) {
    this.quickSort = quickSort;
  }

  public Attribute getAttribute() {
    return attribute;
  }

  public void setAttribute(Attribute attribute) {
    this.attribute = attribute;
  }

  public List<ProductAttribute> getProductsAttributes() {
    return productsAttributes;
  }

  public void setProductsAttributes(List<ProductAttribute> productsAttributes) {
    this.productsAttributes = productsAttributes;
  }
}
