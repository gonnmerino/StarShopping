package com.gonnmerino.ecommerce_eav;

import com.gonnmerino.ecommerce_eav.dtos.ProductAttributeFormDTO;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class getNonNullTest {
/*
  public Object getNonNull(ProductAttributeFormDTO attrDTO) {
    return Stream.of(attrDTO.getValueText(), attrDTO.getValueDecimal(), attrDTO.getAttributeOptionId())
      .filter(Objects::nonNull)
      .findFirst()
      .orElseThrow(); // or use .orElse(null) si quiero evitar la exception
  }

  @Test
  void OptionIdCase(){
    ProductAttributeFormDTO dtoMock = new ProductAttributeFormDTO();
    dtoMock.setAttributeOption(1L);

    Object result = getNonNull(dtoMock);

    assertEquals(1L, result);
  }

  @Test
  void DecimalCase() {
    ProductAttributeFormDTO dtoMock = new ProductAttributeFormDTO();
    dtoMock.setValueDecimal(new BigDecimal("1250.5"));

    Object result = getNonNull(dtoMock);

    assertEquals(new BigDecimal(1250.5), result);
  }

  @Test
  void TextCase() {
    ProductAttributeFormDTO dtoMock = new ProductAttributeFormDTO();
    dtoMock.setValueText("Prueba Texto");

    Object result = getNonNull(dtoMock);

    assertEquals("Prueba Texto", result);
  }

  @Test
  void nullCase() {
    ProductAttributeFormDTO dtoMock = new ProductAttributeFormDTO();
    dtoMock.setValueText(null);
    dtoMock.setValueDecimal(null);
    dtoMock.setAttributeOptionId(null);

    Object result = getNonNull(dtoMock);

    assertEquals(null, result);
  }*/
}
