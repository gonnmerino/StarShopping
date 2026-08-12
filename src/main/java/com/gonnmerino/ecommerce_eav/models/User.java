package com.gonnmerino.ecommerce_eav.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
//import org.springframework.security.core.userdetails.UserDetails;

@Entity
@Table(name = "Users")
public class User extends BaseEntity {

  private String name;
  @Column(unique = true)
  private String email;
  private String password;
  @Column(name = "shipping_address")
  private String shippingAddress;
  @Column(name = "phone_number")
  private String phoneNumber;
  @Column(name = "is_active")
  private Boolean isActive;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
  private List<UserRole> usersRole = new ArrayList<>();

  public User() {
  }

  public User(String name, String email, String password, String shippingAddress, String phoneNumber, Boolean isActive) {
    this.name = name;
    this.email = email;
    this.password = password;
    this.shippingAddress = shippingAddress;
    this.phoneNumber = phoneNumber;
    this.isActive = isActive;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public String getShippingAddress() {
    return shippingAddress;
  }

  public void setShippingAddress(String shippingAddress) {
    this.shippingAddress = shippingAddress;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  public Boolean getActive() {
    return isActive;
  }

  public void setActive(Boolean active) {
    isActive = active;
  }

  public List<UserRole> getUsersRole() {
    return usersRole;
  }

  public void setUsersRole(List<UserRole> usersRole) {
    this.usersRole = usersRole;
  }

}
