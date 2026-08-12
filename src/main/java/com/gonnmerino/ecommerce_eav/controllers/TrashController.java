package com.gonnmerino.ecommerce_eav.controllers;

import com.gonnmerino.ecommerce_eav.models.Product;
import com.gonnmerino.ecommerce_eav.models.ProductVariant;
import com.gonnmerino.ecommerce_eav.repositories.ProductRepository;
import com.gonnmerino.ecommerce_eav.repositories.ProductVariantRepository;
import com.gonnmerino.ecommerce_eav.services.TrashService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dashboard/trash")
public class TrashController {



}