package com.thawanlc.desafio_vosource.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.thawanlc.desafio_vosource.entity.Movimentacao;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {
    
}
