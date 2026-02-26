package com.thawanlc.desafio_vosource.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thawanlc.desafio_vosource.dto.ProductRequest;
import com.thawanlc.desafio_vosource.dto.ProductResponse;
import com.thawanlc.desafio_vosource.dto.ProductUpdate;
import com.thawanlc.desafio_vosource.entity.Product;
import com.thawanlc.desafio_vosource.entity.User;
import com.thawanlc.desafio_vosource.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<Void> saveProduct(User userId, @RequestBody ProductRequest request, int saldoInicial) {
        productService.saveProduct(userId, request, saldoInicial);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public List<Product> listProducts() {
        return productService.listProducts();
    }

    @PutMapping("/{id}/atualizar")
    public ProductResponse attProduct(@PathVariable Long id, @Valid ProductUpdate update) {
        return productService.att(id, update);
    }
    
    
    
}
