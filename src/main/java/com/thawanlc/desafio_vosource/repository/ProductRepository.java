package com.thawanlc.desafio_vosource.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.thawanlc.desafio_vosource.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByCodigoBarras(String codigoBarras);
    
}
