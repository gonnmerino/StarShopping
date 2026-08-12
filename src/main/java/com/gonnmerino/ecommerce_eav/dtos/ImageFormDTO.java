package com.gonnmerino.ecommerce_eav.dtos;

import org.springframework.web.multipart.MultipartFile;

public class ImageFormDTO {
  private Long id;
  private MultipartFile file;
  private String tempId;
  private String tempUrl;
  private String fileName;
  private String url;
  private String alt;
  private Integer orderImage;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public MultipartFile getFile() {
    return file;
  }

  public void setFile(MultipartFile file) {
    this.file = file;
  }

  public String getTempId() {
    return tempId;
  }

  public void setTempId(String tempId) {
    this.tempId = tempId;
  }

  public String getTempUrl() {
    return tempUrl;
  }

  public void setTempUrl(String tempUrl) {
    this.tempUrl = tempUrl;
  }

  public String getFileName() {
    return fileName;
  }

  public void setFileName(String fileName) {
    this.fileName = fileName;
  }

  public String getUrl() {
    return url;
  }

  public void setUrl(String url) {
    this.url = url;
  }

  public String getAlt() {
    return alt;
  }

  public void setAlt(String alt) {
    this.alt = alt;
  }

  public Integer getOrderImage() {
    return orderImage;
  }

  public void setOrderImage(Integer orderImage) {
    this.orderImage = orderImage;
  }
}
