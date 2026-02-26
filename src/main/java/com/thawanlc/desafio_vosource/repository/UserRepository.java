package com.thawanlc.desafio_vosource.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.thawanlc.desafio_vosource.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
}
