package com.gonnmerino.ecommerce_eav.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Attribute")
public class Attribute extends BaseEntity {

  private String name;

  public enum ValueType {
    TEXT("TEXTO"),
    DECIMAL("NUMERICO / DECIMAL"),
    OPTIONAL("LISTA DE OPCIONES");
    private final String displayName;
    ValueType(String displayName) {
      this.displayName = displayName;
    }
    public String getDisplayName() {
      return displayName;
    }
  }
  @Enumerated(EnumType.STRING)
  @Column(name = "value_type", nullable = false)
  private ValueType valueType;

  @Column(name = "unit_symbol", nullable = true)
  private String unitSymbol;
  private boolean isFilterable;

  @OneToMany(mappedBy = "attribute", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
  private List<AttributeOption> options = new ArrayList<>();

  @OneToMany(mappedBy = "attribute", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<CategoryAttribute> categoriesAttributes = new ArrayList<>();

  @OneToMany(mappedBy = "attribute", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<ProductAttribute> productsAttributes = new ArrayList<>();

  public Attribute() {
  }

  public Attribute(String name, ValueType valueType, String unitSymbol, boolean isFilterable) {
    this.name = name;
    this.valueType = valueType;
    this.unitSymbol = unitSymbol;
    this.isFilterable = isFilterable;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public ValueType getValueType() {
    return valueType;
  }

  public void setValueType(ValueType valueType) {
    this.valueType = valueType;
  }

  public String getUnitSymbol() {
    return unitSymbol;
  }

  public void setUnitSymbol(String unitSymbol) {
    this.unitSymbol = unitSymbol;
  }

  public boolean isFilterable() {
    return isFilterable;
  }

  public void setFilterable(boolean filterable) {
    isFilterable = filterable;
  }

  public List<AttributeOption> getOptions() {
    return options;
  }

  public void setOptions(List<AttributeOption> options) {
    this.options = options;
  }

  public List<CategoryAttribute> getCategoriesAttributes() {
    return categoriesAttributes;
  }

  public void setCategoriesAttributes(List<CategoryAttribute> categoriesAttributes) {
    this.categoriesAttributes = categoriesAttributes;
  }

  public List<ProductAttribute> getProductsAttributes() {
    return productsAttributes;
  }

  public void setProductsAttributes(List<ProductAttribute> productsAttributes) {
    this.productsAttributes = productsAttributes;
  }
}
