package com.thawanlc.desafio_vosource.dto;

import jakarta.validation.constraints.Size;

public record ProductUpdate(
    @Size(max = 25)String nome,
    @Size(min = 7, max = 12)String codigoBarras,
    int saldoInicial,
    int quantidadeMinima
) {
    
}
