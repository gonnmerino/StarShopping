package com.gonnmerino.ecommerce_eav.models;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "PurchaseOrder_ProductVariant")
public class PurchaseOrderProductVariant extends BaseEntity {

  @Column(name = "quantity_items")
  private Integer quantityItems;
  @Column(name = "price_at_purchase")
  private BigDecimal priceAtPurchase;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "purchase_order_id", nullable = false)
  private PurchaseOrder purchaseOrder;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "product_variant_id", nullable = false)
  private ProductVariant productVariant;

  public PurchaseOrderProductVariant() {
  }

  public PurchaseOrderProductVariant(Integer quantityItems, BigDecimal priceAtPurchase, PurchaseOrder purchaseOrder, ProductVariant productVariant) {
    this.quantityItems = quantityItems;
    this.priceAtPurchase = priceAtPurchase;
    this.purchaseOrder = purchaseOrder;
    this.productVariant = productVariant;
  }

  public Integer getQuantityItems() {
    return quantityItems;
  }

  public void setQuantityItems(Integer quantityItems) {
    this.quantityItems = quantityItems;
  }

  public BigDecimal getPriceAtPurchase() {
    return priceAtPurchase;
  }

  public void setPriceAtPurchase(BigDecimal priceAtPurchase) {
    this.priceAtPurchase = priceAtPurchase;
  }

  public PurchaseOrder getPurchaseOrder() {
    return purchaseOrder;
  }

  public void setPurchaseOrder(PurchaseOrder purchaseOrder) {
    this.purchaseOrder = purchaseOrder;
  }

  public ProductVariant getProductVariant() {
    return productVariant;
  }

  public void setProductVariant(ProductVariant productVariant) {
    this.productVariant = productVariant;
  }
}
