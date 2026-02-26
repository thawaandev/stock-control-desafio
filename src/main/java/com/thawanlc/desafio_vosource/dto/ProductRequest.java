package com.thawanlc.desafio_vosource.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProductRequest(
    @NotBlank @Size(max = 25) String nome,
    @NotBlank @Size(min = 7, max = 12) String codigoBarras,
    @NotNull int quantidadeMinima,
    int saldoInicial,
    @NotNull LocalDate dataCriacao
) {
    
}
