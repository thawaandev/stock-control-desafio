package com.thawanlc.desafio_vosource.dto;

import java.time.LocalDate;

import com.thawanlc.desafio_vosource.entity.enums.TipoMovimentacao;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MovimentacaoUpdate(
    @NotNull TipoMovimentacao tipoMovimento,
    int quantidade,
    @NotNull LocalDate dataMovimento,
    @Size(max = 100) String descricao,
    @NotNull TipoMovimentacao documento
) {
    
}
