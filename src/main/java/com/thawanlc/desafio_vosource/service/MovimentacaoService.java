package com.thawanlc.desafio_vosource.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import com.thawanlc.desafio_vosource.dto.MovimentacaoRequest;
import com.thawanlc.desafio_vosource.dto.MovimentacaoResponse;
import com.thawanlc.desafio_vosource.dto.MovimentacaoUpdate;
import com.thawanlc.desafio_vosource.entity.Movimentacao;
import com.thawanlc.desafio_vosource.entity.Product;
import com.thawanlc.desafio_vosource.entity.User;
import com.thawanlc.desafio_vosource.entity.enums.Role;
import com.thawanlc.desafio_vosource.entity.enums.TipoMovimentacao;
import com.thawanlc.desafio_vosource.mapper.MovimentacaoMapper;
import com.thawanlc.desafio_vosource.repository.MovimentacaoRepository;
import com.thawanlc.desafio_vosource.repository.ProductRepository;

import jakarta.validation.Valid;

@Service
public class MovimentacaoService {
    
    @Autowired
    private MovimentacaoRepository movimentacaoRepository;
    @Autowired
    private ProductRepository productRepository;

    @PreAuthorize("hasRole('OPERADOR')")
    public MovimentacaoResponse entrada(Long productId, @Valid MovimentacaoRequest request) {

        Product p = productRepository.findById(productId).orElseThrow(
            () -> new RuntimeException("Product ["+ productId + "] não encontrado"));

        Movimentacao m = new Movimentacao();
        m.setProduct(p);
        m.setTipoMovimento(TipoMovimentacao.ENTRADA);
        m.setQuantidade(request.quantidade());
        m.setDataMovimento(LocalDate.now());
        m.setDocumento(request.documento());


        movimentacaoRepository.saveAndFlush(m);
        return MovimentacaoMapper.toResponse(m);
    }

    @PreAuthorize("hasRole('OPERADOR')")
    public MovimentacaoResponse saida(Long productId, @Valid MovimentacaoRequest request) {

        Product p = productRepository.findById(productId).orElseThrow(
            () -> new RuntimeException("Product ["+ productId + "] não encontrado"));

        Movimentacao m = new Movimentacao();
        m.setProduct(p);
        m.setTipoMovimento(TipoMovimentacao.SAIDA);
        m.setQuantidade(request.quantidade());
        m.setDataMovimento(LocalDate.now());
        m.setDocumento(request.documento());

        movimentacaoRepository.saveAndFlush(m);
        return MovimentacaoMapper.toResponse(m);
    }

    @PreAuthorize("hasRole('GERENTE')")
    public MovimentacaoResponse attMov(User user, Long productId, @Valid MovimentacaoUpdate update) {

        if(user.getRole() != Role.GERENTE) {
            throw new RuntimeException("Sem permissão suficiente");
        }

        Movimentacao m = movimentacaoRepository.findById(productId).orElseThrow(
            () -> new RuntimeException("ID de Movimentação não encontrado."));

        m.setTipoMovimento(update.tipoMovimento());
        m.setDataMovimento(LocalDate.now());
        m.setDocumento(update.documento());
        MovimentacaoMapper.merge(m, update);
        movimentacaoRepository.saveAndFlush(m);
        return MovimentacaoMapper.toResponse(m);
    }

}
