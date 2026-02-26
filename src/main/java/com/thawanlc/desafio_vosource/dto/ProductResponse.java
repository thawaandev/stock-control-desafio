package com.thawanlc.desafio_vosource.dto;

import java.time.LocalDate;

public record ProductResponse(
    Long id,
    String nome,
    String codigoBarras,
    int quantidadeMinima,
    int saldoInicial,
    LocalDate dataCriacao
) {
    
}
