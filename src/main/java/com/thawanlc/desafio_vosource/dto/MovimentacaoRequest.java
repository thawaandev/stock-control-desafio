package com.thawanlc.desafio_vosource.dto;

import java.time.LocalDate;

import com.thawanlc.desafio_vosource.entity.Product;
import com.thawanlc.desafio_vosource.entity.enums.TipoMovimentacao;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MovimentacaoRequest(
    @NotNull Product productId,
    @NotNull TipoMovimentacao tipoMovimento,
    @NotNull int quantidade,
    @NotNull LocalDate dataMovimento,
    @NotBlank @Size(max = 100) String descricao,
    @NotNull TipoMovimentacao documento
) {
    
}
