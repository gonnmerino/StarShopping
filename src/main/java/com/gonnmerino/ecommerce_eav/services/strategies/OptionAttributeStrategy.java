package com.gonnmerino.ecommerce_eav.services.strategies;

import com.gonnmerino.ecommerce_eav.dtos.AttributeFormDTO;
import com.gonnmerino.ecommerce_eav.models.Attribute;
import com.gonnmerino.ecommerce_eav.models.AttributeOption;
import com.gonnmerino.ecommerce_eav.repositories.AttributeOptionRepository;
import com.gonnmerino.ecommerce_eav.repositories.AttributeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component("OPTION")
public class OptionAttributeStrategy implements AttributeSaveStrategy {

  @Autowired
  private AttributeOptionRepository attributeOptionRepository;

  @Autowired
  private AttributeRepository attributeRepository;

  @Override
  public boolean stratType(String type) {
    return "OPTIONAL".equals(type);
  }

  @Override
  public void saveAttribute(Long id, AttributeFormDTO dto) {
    if (dto.getName() == null || dto.getName().isBlank()) {
      throw new IllegalArgumentException("Coloca un nombre al atributo.");
    }

    Attribute attribute = (id != null) ? attributeRepository.findById(id).orElseThrow(() -> new RuntimeException("Atributo no encontrado")) : new Attribute();
    attribute.setName(dto.getName().trim());
    attribute.setValueType(Attribute.ValueType.OPTIONAL);
    Attribute savedAttribute = attributeRepository.save(attribute);

    if (id != null) {
      List<AttributeOption> existingOptions = attributeOptionRepository.findByAttributeId(id);
      attributeOptionRepository.deleteAll(existingOptions);

      if (savedAttribute.getOptions() != null) {
        savedAttribute.getOptions().clear();
      }
    }

    String raw = dto.getRawData();
    if (raw != null && !raw.isBlank()) {
      List<String> options = Arrays.stream(raw.split(",\\s*"))
        .map(String::trim)
        .filter(opt -> !opt.isBlank())
        .distinct()
        .toList();

      for (String optionName : options) {
        AttributeOption attributeOption = new AttributeOption();
        attributeOption.setName(optionName);
        attributeOption.setAttribute(savedAttribute);
        attributeOptionRepository.save(attributeOption);
      }
    }
  }
}