package com.gonnmerino.ecommerce_eav.models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.*;

@Entity
@Table(name = "Product_Variant")
public class ProductVariant extends BaseEntity {

  private String name;
  @Column(columnDefinition = "TEXT")
  private String description;
  private BigDecimal price;
  private String slug;
  private String sku;
  private int stock;

  public enum PublicationStatus {
    DRAFT,
    PUBLISHED,
    DELETED,
  }
  @Column(name = "publication_status")
  @Enumerated(EnumType.STRING)
  private PublicationStatus publicationStatus = PublicationStatus.PUBLISHED;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "product_id", nullable = false)
  private Product product;

  @OneToMany(mappedBy = "productVariant", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<PurchaseOrderProductVariant> purchasesOrdersProductsVariants = new HashSet<>();

  @OneToMany(mappedBy = "productVariant", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<VariantAttribute> productsAttributes = new HashSet<>();

  @OrderBy("id ASC")
  @OneToMany(mappedBy = "productVariant", cascade = CascadeType.ALL)
  private Set<ProductImage> productsImages = new HashSet<>();

  public void addProductAttribute(VariantAttribute variantAttribute) {
    this.productsAttributes.add(variantAttribute);
    variantAttribute.setProductVariant(this);
  }

  public void addPurchaseOrderProductVariant(PurchaseOrderProductVariant item) {
    this.purchasesOrdersProductsVariants.add(item);
    item.setProductVariant(this);
  }

  public ProductVariant() {
  }

  private ProductVariant(Builder builder) {
    this.name = builder.name;
    this.description = builder.description;
    this.price = builder.price;
    this.slug = builder.slug;
    this.sku = builder.sku;
    this.stock = builder.stock;
    this.publicationStatus = builder.publicationStatus;
    this.product = builder.product;
  }

  public static Builder builder() {
    return new Builder();
  }

  public String getName() {
    return name;
  }

  public String getDescription() {
    return description;
  }

  public BigDecimal getPrice() {
    return price;
  }

  public String getSlug() {
    return slug;
  }

  public String getSku() {
    return sku;
  }

  public int getStock() {
    return stock;
  }

  public PublicationStatus getPublicationStatus() {
    return publicationStatus;
  }

  public Product getProduct() {
    return product;
  }

  public Set<PurchaseOrderProductVariant> getPurchasesOrdersProductsVariants() {
    return purchasesOrdersProductsVariants;
  }

  public void setPurchasesOrdersProductsVariants(Set<PurchaseOrderProductVariant> purchasesOrdersProductsVariants) {
    this.purchasesOrdersProductsVariants = purchasesOrdersProductsVariants;
  }

  public Set<ProductImage> getProductsImages() {
    return productsImages;
  }

  public void setProductsImages(Set<ProductImage> productsImages) {
    this.productsImages = productsImages;
  }

  public Set<VariantAttribute> getProductsAttributes() {
    return productsAttributes;
  }

  public void setProductsAttributes(Set<VariantAttribute> productsAttributes) {
    this.productsAttributes = productsAttributes;
  }

  public void setPublicationStatus(PublicationStatus publicationStatus) {
    this.publicationStatus = publicationStatus;
  }

  public void setProduct(Product product) {
    this.product = product;
  }

  public static class Builder {
    private String name;
    private String description;
    private BigDecimal price;
    private String slug;
    private String sku;
    private int stock;
    private PublicationStatus publicationStatus;
    private Product product;

    public Builder() {

    }

    public Builder name(String name) {
      this.name = name;
      return this;
    }

    public Builder description(String description) {
      this.description = description;
      return this;
    }

    public Builder price(BigDecimal price) {
      this.price = price;
      return this;
    }

    public Builder slug(String slug) {
      this.slug = slug;
      return this;
    }

    public Builder sku(String sku) {
      this.sku = sku;
      return this;
    }

    public Builder stock(int stock) {
      this.stock = stock;
      return this;
    }

    public Builder publicationStatus(PublicationStatus publicationStatus) {
      this.publicationStatus = publicationStatus;
      return this;
    }

    public Builder product(Product product) {
      this.product = product;
      return this;
    }

    public ProductVariant build() {
      return new ProductVariant(this);
    }
  }

  public String getVariantStatusNormalize(){
    return switch(getPublicationStatus()) {
      case DRAFT -> "BORRADOR";
      case PUBLISHED -> "PUBLICADO";
      case DELETED -> "ELIMINADO";
    };
  }

  public String getMainImageUrl() {
    if (productsImages != null && !productsImages.isEmpty()) {
      ProductImage firstProductImage = productsImages.iterator().next();
      if (firstProductImage.getImage() != null) {
        return firstProductImage.getImage().getUrl();
      }
    }
    return null;
  }
  public int getImagesCount() {
    return productsImages != null ? productsImages.size() : 0;
  }
}