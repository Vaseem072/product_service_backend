package com.telus.digital.service;

import com.telus.digital.Dto.ResponseDto;
import com.telus.digital.entity.Product;
import com.telus.digital.repository.ProductRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;
@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;

    @Override
    public List<Product> getAllProducts() {
        log.info("this is time {} a", LocalDateTime.now());
        return productRepository.findAll();
    }
    public Integer add(int a,int b){
        return a+b;
    }

    @Override
    public ResponseDto saveProduct(Product product) {
        Product prod = productRepository.save(product);

        return new ResponseDto(prod.getPId(), "Product is created");
    }

    @Override
    public Product getCustomerById(UUID uuid) {
        return productRepository.findById(uuid).orElseThrow();
    }

    @Override
    public ResponseDto updateProduct(UUID uuid, Product product) {
        Optional<Product> byId = productRepository.findById(uuid);
        if (byId.isPresent()) {
            Product product1 = byId.get();
            product1.setName(product.getName());
            product1.setDescription(product.getDescription());
            product1.setStockQuantity(product.getStockQuantity());
            product1.setPrice(product.getPrice());
            productRepository.save(product1);
        } else {
            return new ResponseDto(uuid, "Product is not found");
        }
        return new ResponseDto(uuid, "Product is updated successfully");
    }

    @Override
    public ResponseDto deleteProduct(UUID uuid) {
        Optional<Product> byId = productRepository.findById(uuid);
        if (byId.isPresent()) {
            Product product = byId.get();
            productRepository.deleteById(product.getPId());
        } else {
            return new ResponseDto(uuid, " Product is not present for deletion ");
        }
        return new ResponseDto(uuid, "Product Deleted Successfully");
    }
}

