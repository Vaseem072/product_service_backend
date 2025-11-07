package com.telus.digital.service;

import com.telus.digital.Dto.ResponseDto;
import com.telus.digital.entity.Product;

import java.util.List;
import java.util.UUID;

public interface ProductService {
    public List<Product> getAllProducts();

    public ResponseDto saveProduct(Product product);

    public Product getCustomerById(UUID uuid);

    public ResponseDto updateProduct(UUID uuid, Product product);

    public ResponseDto deleteProduct(UUID uuid);
}