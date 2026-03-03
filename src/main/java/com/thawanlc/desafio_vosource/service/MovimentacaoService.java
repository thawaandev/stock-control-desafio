package com.thawanlc.desafio_vosource.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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

    private List<Movimentacao> movimentacoes = new ArrayList<>();

    @PreAuthorize("hasRole('OPERADOR')")
    public MovimentacaoResponse entrada(Long productId, @Valid MovimentacaoRequest request) {

        Product p = productRepository.findById(productId).orElseThrow(
            () -> new RuntimeException("Product ["+ productId + "] não encontrado"));

        Movimentacao m = new Movimentacao();
        m.setProduct(p);
        m.setTipoMovimento(TipoMovimentacao.ENTRADA);
        m.setQuantidade(request.quantidade());
        m.setDataMovimento(LocalDate.now());
        if(request.documento().equals(TipoMovimentacao.ENTRADA) || request.documento().equals(TipoMovimentacao.SAIDA)) m.setDocumento(request.documento());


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
        if(request.documento().equals(TipoMovimentacao.ENTRADA) || request.documento().equals(TipoMovimentacao.SAIDA)) m.setDocumento(request.documento());

        movimentacaoRepository.saveAndFlush(m);
        return MovimentacaoMapper.toResponse(m);
    }

    @PreAuthorize("hasRole('GERENTE')")
    public MovimentacaoResponse attMov(User user, Long productId, @Valid MovimentacaoUpdate update) {

        if(!Role.GERENTE.equals(user.getRole())) {
            throw new RuntimeException("Sem permissão suficiente");
        }

        Movimentacao m = movimentacaoRepository.findById(productId).orElseThrow(
            () -> new RuntimeException("ID de Movimentação não encontrado."));

        if(update.tipoMovimento().equals(TipoMovimentacao.AJUSTE_ENTRADA) || update.tipoMovimento().equals(TipoMovimentacao.AJUSTE_SAIDA)) m.setTipoMovimento(update.tipoMovimento());
        m.setDataMovimento(LocalDate.now());
        if(update.documento().equals(TipoMovimentacao.ENTRADA) || update.documento().equals(TipoMovimentacao.SAIDA)) m.setDocumento(update.documento());
        MovimentacaoMapper.merge(m, update);
        movimentacaoRepository.saveAndFlush(m);
        return MovimentacaoMapper.toResponse(m);
    }

    public List<Movimentacao> filtrarPorTipoMovimento(TipoMovimentacao tipo) {
        return movimentacoes.stream()
            .filter(m -> m.getTipoMovimento() == tipo)
            .toList();
    }

    public List<Movimentacao> filtrarPorPeriodo(LocalDate inicio, LocalDate fim) {
    return movimentacoes.stream()
            .filter(m -> !m.getDataMovimento().isBefore(inicio) &&
                         !m.getDataMovimento().isAfter(fim))
            .toList();
}

}
