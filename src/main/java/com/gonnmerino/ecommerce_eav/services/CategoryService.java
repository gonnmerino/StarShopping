package com.gonnmerino.ecommerce_eav.services;

import java.util.List;

import com.gonnmerino.ecommerce_eav.dtos.CategoryFormDTO;
import com.gonnmerino.ecommerce_eav.repositories.ProductCategoryRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gonnmerino.ecommerce_eav.models.Category;
import com.gonnmerino.ecommerce_eav.repositories.CategoryRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoryService {

  @Autowired
  private CategoryRepository categoryRepository;
  @Autowired
  private ProductCategoryRepository productCategoryRepository;

  @Transactional
  public void save(CategoryFormDTO categoryForm) {
    if (categoryForm.getName() == null && categoryForm.getName().isBlank()) {
      throw new IllegalArgumentException("El nombre de la categoria no puede estar vacio!");
    }
    if (categoryRepository.existsByName(categoryForm.getName())) {
      throw new IllegalArgumentException("Ya existe una categoria con este nombre!");
    }
    Category category = new Category();
    category.setName(categoryForm.getName());
    categoryRepository.save(category);
  }

  @Transactional
  public void edit(Long id, CategoryFormDTO categoryFormDTO){
    Category cat = categoryRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Esta id de categoria no existe!"));
    cat.setName(categoryFormDTO.getName());
    categoryRepository.save(cat);
  }

  @Transactional
  public void delete(Long id){
    Category category = categoryRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Esta id de categoria no existe!"));
    long totalProducts = productCategoryRepository.countByCategoryId(id);

    if(totalProducts > 0){
      throw new IllegalArgumentException("No se puede eliminar la categoria porque tiene " + totalProducts + " Productos asignados. Cambialos y volvelo a intentar!" );
    }
    categoryRepository.delete(category);
  }
}
