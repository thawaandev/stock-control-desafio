package com.thawanlc.desafio_vosource.entity;

import com.thawanlc.desafio_vosource.entity.enums.Role;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {

    private String nome;
    private Role role;

    
}
