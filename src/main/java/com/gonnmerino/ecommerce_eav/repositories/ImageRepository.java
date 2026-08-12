package com.gonnmerino.ecommerce_eav.repositories;

import com.gonnmerino.ecommerce_eav.models.Image;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImageRepository extends JpaRepository<Image, Long> {

}
