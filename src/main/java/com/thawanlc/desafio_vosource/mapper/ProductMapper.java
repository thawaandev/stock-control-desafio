package com.thawanlc.desafio_vosource.mapper;


import org.springframework.stereotype.Component;

import com.thawanlc.desafio_vosource.dto.ProductResponse;
import com.thawanlc.desafio_vosource.dto.ProductUpdate;
import com.thawanlc.desafio_vosource.entity.Product;
@Component
public class ProductMapper {
    
    public static ProductResponse toResponse(Product p) {
        return new ProductResponse(
            p.getId(),
            p.getNome(),
            p.getCodigoBarras(),
            p.getQuantidadeMinima(),
            p.getSaldoInicial(),
            p.getDataCriacao()
        );
    }

    public static void merge(Product entity, ProductUpdate update) {
        if(update.nome() != null) {
            entity.setNome(update.nome());
        }
        if(update.codigoBarras() != null) {
            entity.setCodigoBarras(update.codigoBarras());
        }
        if(update.quantidadeMinima() != 0) {
            entity.setQuantidadeMinima(update.quantidadeMinima());
        }
    }



    

}
