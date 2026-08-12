package com.gonnmerino.ecommerce_eav.services;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.gonnmerino.ecommerce_eav.dtos.*;
import com.gonnmerino.ecommerce_eav.models.*;
import com.gonnmerino.ecommerce_eav.repositories.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ProductService {

  @Autowired
  private CategoryRepository categoryRepository;
  @Autowired
  private ProductCategoryRepository productCategoryRepository;
  @Autowired
  private ProductRepository productRepository;
  @Autowired
  private ProductAttributeRepository productAttributeRepository;
  @Autowired
  private AttributeOptionRepository attributeOptionRepository;
  @Autowired
  private ProductVariantRepository productVariantRepository;
  @Autowired
  private AttributeRepository attributeRepository;
  @Autowired
  private ImageRepository imageRepository;
  @Autowired
  private ProductImageRepository productImageRepository;

  private static final Path TEMP_DIR = Paths.get("uploads/tempFiles");
  private static final Path PERM_DIR = Paths.get("uploads/productsFiles");

  @Transactional
  public void sendProductToTrash(Long id) {
    Product product = productRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Producto no encontrado"));
    product.setPublicationStatus(Product.PublicationStatus.DELETED);
    for (ProductVariant variant : product.getVariants()) {
      variant.setPublicationStatus(ProductVariant.PublicationStatus.DELETED);
      productVariantRepository.save(variant);
    }
    productRepository.save(product);
  }

  @Transactional
  public void sendVariantToTrash(Long id) {
    ProductVariant variant = productVariantRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Variante no encontrada"));
    variant.setPublicationStatus(ProductVariant.PublicationStatus.DELETED);
    productVariantRepository.save(variant);
  }

  public String saveTempFile(MultipartFile file) {
    if (file == null || file.isEmpty()) return null;
    try {
      if (!Files.exists(TEMP_DIR)) Files.createDirectories(TEMP_DIR);
      String uniqueName = UUID.randomUUID() + "_" + file.getOriginalFilename();
      Path destination = TEMP_DIR.resolve(uniqueName);
      Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);
      return "/uploads/tempFiles/" + uniqueName;
    } catch (IOException e) {
      throw new RuntimeException("Error al guardar la imagen temporal: " + e.getMessage(), e);
    }
  }

  private String moveToPermanentStorage(String tempUrl) {
    if (tempUrl == null || tempUrl.isBlank()) return null;
    try {
      String fileName = Paths.get(tempUrl).getFileName().toString();
      Path sourcePath = TEMP_DIR.resolve(fileName);
      if (!Files.exists(sourcePath)) return tempUrl;
      if (!Files.exists(PERM_DIR)) Files.createDirectories(PERM_DIR);
      Path targetPath = PERM_DIR.resolve(fileName);
      Files.move(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
      return "/uploads/productsFiles/" + fileName;
    } catch (IOException e) {
      throw new RuntimeException("Error al mover la imagen a su destino definitivo: " + e.getMessage(), e);
    }
  }

  @Transactional
  public void saveOrEditProductFormDTO(ProductFormDTO dto) {
    if (dto.getId() != null) {
      editProductFromDTO(dto);
    } else {
      createProductFromDTO(dto);
    }
  }

  private void createProductFromDTO(ProductFormDTO dto) {
    if (dto.getName() == null || dto.getName().isBlank())
      throw new IllegalArgumentException("Coloca un nombre al producto para poder crearlo.");

    Product product = new Product();
    product.setName(dto.getName());
    product.setPublicationStatus(Product.PublicationStatus.PUBLISHED);
    productRepository.save(product);

    saveCategory(product, dto.getCategoryId());
    saveProductAttributes(product, dto);
    saveVariants(product, dto);
  }

  private void editProductFromDTO(ProductFormDTO dto) {
    Product product = productRepository.findById(dto.getId()).orElseThrow(() -> new EntityNotFoundException("Producto no encontrado"));

    if (dto.getName() == null || dto.getName().isBlank())
      throw new IllegalArgumentException("Coloca un nombre al producto.");

    product.setName(dto.getName());
    productRepository.save(product);

    productCategoryRepository.deleteByProduct(product);
    saveCategory(product, dto.getCategoryId());

    productAttributeRepository.deleteByProduct(product);
    saveProductAttributes(product, dto);

    for (ProductVariant variant : productVariantRepository.findByProduct(product)) {
      productAttributeRepository.deleteByProductVariant(variant);
      productImageRepository.deleteByProductVariant(variant);
      productVariantRepository.delete(variant);
    }
    saveVariants(product, dto);
  }

  private void saveCategory(Product product, Long categoryId) {
    if (categoryId == null) return;
    Category category = categoryRepository.findById(categoryId)
      .orElseThrow(() -> new EntityNotFoundException("La categoría no existe"));
    ProductCategory pc = new ProductCategory();
    pc.setCategory(category);
    pc.setProduct(product);
    productCategoryRepository.save(pc);
  }

  private void saveProductAttributes(Product product, ProductFormDTO dto) {
    if (dto.getAttributesProduct() == null) return;
    for (ProductAttributeFormDTO attrDto : dto.getAttributesProduct()) {
      ProductAttribute pa = new ProductAttribute();
      pa.setProduct(product);
      pa.setProductVariant(null);
      Attribute attribute = attributeRepository.findById(attrDto.getAttributeId()).orElseThrow(() -> new EntityNotFoundException("Atributo no encontrado"));
      pa.setAttribute(attribute);
      applyAttributeValue(pa, attrDto);
      productAttributeRepository.save(pa);
    }
  }

  private void saveVariants(Product product, ProductFormDTO dto) {
    if (dto.getVariants() == null) return;
    for (VariantFormDTO variantDto : dto.getVariants()) {
      if (variantDto.getVariantName() == null || variantDto.getVariantName().isBlank())
        throw new IllegalArgumentException("Coloca un nombre a la variante para poder crearla.");
      if (variantDto.getVariantPrice() == null)
        throw new IllegalArgumentException("No podes guardar porque falta agregar un precio.");

      ProductVariant variant = ProductVariant.builder()
        .name(variantDto.getVariantName())
        .description(variantDto.getVariantDescription())
        .stock(variantDto.getVariantStock())
        .sku(variantDto.getSku())
        .slug(variantDto.getSku())
        .price(variantDto.getVariantPrice())
        .product(product)
        .publicationStatus(ProductVariant.PublicationStatus.PUBLISHED)
        .build();
      productVariantRepository.save(variant);

      if (variantDto.getAttributesVariant() != null) {
        for (ProductAttributeFormDTO attrDTO : variantDto.getAttributesVariant()) {
          VariantAttribute va = new VariantAttribute();
          va.setProduct(null);
          va.setProductVariant(variant);
          Attribute attribute = attributeRepository.findById(attrDTO.getAttributeId()).orElseThrow(() -> new EntityNotFoundException("Atributo de variante no encontrado"));
          va.setAttribute(attribute);
          applyAttributeValue(va, attrDTO);
          productAttributeRepository.save(va);
        }
      }

      int order = 0;
      if (variantDto.getImage() != null) {
        for (ImageFormDTO imgDto : variantDto.getImage()) {
          if (imgDto.getTempUrl() == null || imgDto.getTempUrl().isBlank()) continue;
          String permUrl = moveToPermanentStorage(imgDto.getTempUrl());
          Image image = new Image();
          image.setUrl(permUrl);
          image.setAlt(imgDto.getAlt() != null ? imgDto.getAlt() : variant.getName());
          image.setTemp(false);
          imageRepository.save(image);
          ProductImage pi = new ProductImage();
          pi.setImage(image);
          pi.setProduct(product);
          pi.setProductVariant(variant);
          pi.setOrderImage(order);
          productImageRepository.save(pi);
          order++;
        }
      }
    }
  }

  private void applyAttributeValue(ProductAttribute pa, ProductAttributeFormDTO dto) {
    AttributeType type = getType(dto);
    if (type == null) return;
    switch (type) {
      case TEXT -> pa.setValueText(dto.getValueText());
      case DECIMAL -> pa.setValueDecimal(BigDecimal.valueOf(dto.getValueDecimal()));
      case OPTIONAL -> {
        AttributeOption option = attributeOptionRepository.findById(dto.getAttributeOptionId()).orElseThrow(() -> new EntityNotFoundException("Opcion de atributo no encontrada"));
        pa.setAttributeOption(option);
      }
    }
  }

  @Transactional(readOnly = true)
  public ProductFormDTO toFormDTO(Long productId) {
    Product product = productRepository.findById(productId).orElseThrow(() -> new EntityNotFoundException("Producto no encontrado"));

    ProductFormDTO dto = new ProductFormDTO();
    dto.setId(product.getId());
    dto.setName(product.getName());

    productCategoryRepository.findByProduct(product).ifPresent(pc -> dto.setCategoryId(pc.getCategory().getId()));

    List<ProductAttributeFormDTO> productAttrs = new ArrayList<>();
    for (ProductAttribute pa : productAttributeRepository.findByProduct(product)) {
      ProductAttributeFormDTO attrDto = new ProductAttributeFormDTO();
      attrDto.setAttributeId(pa.getAttribute().getId());
      attrDto.setKey(String.valueOf(pa.getAttribute().getValueType()));
      attrDto.setAvailableOptions(pa.getAttribute().getOptions());
      attrDto.setValueText(pa.getValueText());
      attrDto.setValueDecimal(pa.getValueDecimal() != null ? pa.getValueDecimal().doubleValue() : null);
      if (pa.getAttributeOption() != null) attrDto.setAttributeOptionId(pa.getAttributeOption().getId());
      productAttrs.add(attrDto);
    }
    dto.setAttributesProduct(productAttrs);

    List<VariantFormDTO> variants = new ArrayList<>();
    for (ProductVariant variant : productVariantRepository.findByProduct(product)) {
      VariantFormDTO vDto = new VariantFormDTO();
      vDto.setVariantName(variant.getName());
      vDto.setVariantDescription(variant.getDescription());
      vDto.setVariantStock(variant.getStock());
      vDto.setVariantPrice(variant.getPrice());
      vDto.setSku(variant.getSku());

      List<ProductAttributeFormDTO> variantAttrs = new ArrayList<>();
      for (ProductAttribute va : productAttributeRepository.findByProductVariant(variant)) {
        ProductAttributeFormDTO vaDto = new ProductAttributeFormDTO();
        vaDto.setAttributeId(va.getAttribute().getId());
        vaDto.setKey(String.valueOf(va.getAttribute().getValueType()));
        vaDto.setAvailableOptions(va.getAttribute().getOptions());
        vaDto.setValueText(va.getValueText());
        vaDto.setValueDecimal(va.getValueDecimal() != null ? va.getValueDecimal().doubleValue() : null);
        if (va.getAttributeOption() != null) vaDto.setAttributeOptionId(va.getAttributeOption().getId());
        variantAttrs.add(vaDto);
      }
      vDto.setAttributesVariant(variantAttrs);

      List<ImageFormDTO> images = new ArrayList<>();
      for (ProductImage pi : productImageRepository.findByProductVariantOrderByOrderImageAsc(variant)) {
        ImageFormDTO imgDto = new ImageFormDTO();
        imgDto.setTempUrl(pi.getImage().getUrl());
        imgDto.setFileName(pi.getImage().getUrl());
        imgDto.setAlt(pi.getImage().getAlt());
        images.add(imgDto);
      }
      if (images.isEmpty()) images.add(new ImageFormDTO());
      vDto.setImage(images);

      variants.add(vDto);
    }
    dto.setVariants(variants);

    return dto;
  }

  public enum AttributeType {TEXT, DECIMAL, OPTIONAL}

  public AttributeType getType(ProductAttributeFormDTO attrDTO) {
    if (attrDTO.getValueText() != null) return AttributeType.TEXT;
    if (attrDTO.getValueDecimal() != null) return AttributeType.DECIMAL;
    if (attrDTO.getAttributeOptionId() != null) return AttributeType.OPTIONAL;
    return null;
  }
}