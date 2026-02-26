package com.thawanlc.desafio_vosource.dto;

import java.time.LocalDate;

import com.thawanlc.desafio_vosource.entity.Product;
import com.thawanlc.desafio_vosource.entity.enums.TipoMovimentacao;

public record MovimentacaoResponse(
    Long id,
    Product productId,
    TipoMovimentacao tipoMovimento,
    int quantidade,
    LocalDate dataMovimento,
    String descricao,
    TipoMovimentacao documento
) {
    
}
