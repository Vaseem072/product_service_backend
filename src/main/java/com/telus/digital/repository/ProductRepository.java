package com.telus.digital.repository;

import com.telus.digital.entity.Product;
import com.telus.digital.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
public interface ProductRepository extends JpaRepository<Product,UUID>{
}

