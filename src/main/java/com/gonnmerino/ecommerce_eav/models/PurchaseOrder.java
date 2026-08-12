package com.gonnmerino.ecommerce_eav.models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "PurchaseOrder")
public class PurchaseOrder extends BaseEntity {

  public enum StatusOrder {
    PAID,
    REFUNDED,
    PENDING,
    CANCELED,
    PREPARING,
    IN_SHIPPING,
    PROBLEM_IN_SHIPPING,
    DELIVERED,
  }

  @Enumerated(EnumType.STRING)
  @Column(name = "status_order")
  private StatusOrder statusOrder;

  @Column(name = "total_price")
  private BigDecimal totalPrice;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id")
  private User user;

  @OneToMany(mappedBy = "purchaseOrder", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<PurchaseOrderProductVariant> purchasesOrdersProductsVariants = new ArrayList<>();

  public PurchaseOrder() {
  }

  public PurchaseOrder(StatusOrder statusOrder, BigDecimal totalPrice, User user) {
    this.statusOrder = statusOrder;
    this.totalPrice = totalPrice;
    this.user = user;
  }

  public StatusOrder getStatusOrder() {
    return statusOrder;
  }

  public void setStatusOrder(StatusOrder statusOrder) {
    this.statusOrder = statusOrder;
  }

  public BigDecimal getTotalPrice() {
    return totalPrice;
  }

  public void setTotalPrice(BigDecimal totalPrice) {
    this.totalPrice = totalPrice;
  }

  public User getUser() {
    return user;
  }

  public void setUser(User user) {
    this.user = user;
  }

  public List<PurchaseOrderProductVariant> getPurchasesOrdersProductsVariants() {
    return purchasesOrdersProductsVariants;
  }

  public void setPurchasesOrdersProductsVariants(List<PurchaseOrderProductVariant> purchasesOrdersProductsVariants) {
    this.purchasesOrdersProductsVariants = purchasesOrdersProductsVariants;
  }
}
