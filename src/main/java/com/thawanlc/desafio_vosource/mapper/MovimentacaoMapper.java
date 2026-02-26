package com.thawanlc.desafio_vosource.mapper;

import com.thawanlc.desafio_vosource.dto.MovimentacaoResponse;
import com.thawanlc.desafio_vosource.dto.MovimentacaoUpdate;
import com.thawanlc.desafio_vosource.entity.Movimentacao;

public class MovimentacaoMapper {
    

    public static MovimentacaoResponse toResponse(Movimentacao m) {
        return new MovimentacaoResponse(
            m.getId(),
            m.getProduct(),
            m.getTipoMovimento(),
            m.getQuantidade(),
            m.getDataMovimento(),
            m.getDescricao(),
            m.getDocumento()
        );
    }

    public static void merge(Movimentacao entity, MovimentacaoUpdate update) {
        if(update.quantidade() != 0) {
            entity.setQuantidade(update.quantidade());
        } else {
            throw new RuntimeException("Quantidade não pode ser igual a 0");
        }
        if(update.descricao() != null) {
            entity.setDescricao(update.descricao());
        } 
    }
}
