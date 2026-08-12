package com.gonnmerino.ecommerce_eav.models;

import jakarta.persistence.*;

@Entity
@Table(name = "Category_Attribute")
public class CategoryAttribute extends BaseEntity{

  private boolean isRequired;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "category_id", nullable = false)
  private Category category;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "attribute_id", nullable = false)
  private Attribute attribute;

  public CategoryAttribute() {
  }

  public CategoryAttribute(boolean isRequired, Category category, Attribute attribute) {
    this.isRequired = isRequired;
    this.category = category;
    this.attribute = attribute;
  }

  public boolean isRequired() {
    return isRequired;
  }

  public void setRequired(boolean required) {
    isRequired = required;
  }

  public Category getCategory() {
    return category;
  }

  public void setCategory(Category category) {
    this.category = category;
  }

  public Attribute getAttribute() {
    return attribute;
  }

  public void setAttribute(Attribute attribute) {
    this.attribute = attribute;
  }
}
