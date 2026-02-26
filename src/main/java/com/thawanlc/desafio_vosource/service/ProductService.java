package com.thawanlc.desafio_vosource.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import com.thawanlc.desafio_vosource.dto.ProductRequest;
import com.thawanlc.desafio_vosource.dto.ProductResponse;
import com.thawanlc.desafio_vosource.dto.ProductUpdate;
import com.thawanlc.desafio_vosource.entity.Movimentacao;
import com.thawanlc.desafio_vosource.entity.Product;
import com.thawanlc.desafio_vosource.entity.User;
import com.thawanlc.desafio_vosource.entity.enums.Role;
import com.thawanlc.desafio_vosource.entity.enums.TipoMovimentacao;
import com.thawanlc.desafio_vosource.mapper.ProductMapper;
import com.thawanlc.desafio_vosource.repository.MovimentacaoRepository;
import com.thawanlc.desafio_vosource.repository.ProductRepository;

import jakarta.validation.Valid;

@Service
public class ProductService {

    
    private final ProductRepository productRepository;
    private final MovimentacaoRepository movimentacaoRepository;

    public ProductService(ProductRepository productRepository, MovimentacaoRepository movimentacaoRepository, MovimentacaoService movimentacaoService) {
        this.productRepository = productRepository;
        this.movimentacaoRepository = movimentacaoRepository;
    }

    @PreAuthorize("hasRole('GERENTE')")
    public ProductResponse saveProduct(User user, @Valid ProductRequest request, int saldoInicial) {

        if(user.getRole() != Role.GERENTE) {
            throw new RuntimeException("Sem permissão suficiente.");
        }

        if(productRepository.existsByCodigoBarras(request.codigoBarras())) {
            throw new RuntimeException("Código de Barras já cadastrado");
        }

        if(request.saldoInicial() < request.quantidadeMinima()) {
            throw new RuntimeException("Saldo inicial não pode ser menor que quantidade mínima");
        }

        

        Product p = new Product();
        p.setNome(request.nome());
        p.setCodigoBarras(request.codigoBarras());
        p.setQuantidadeMinima(request.quantidadeMinima());
        p.setarSaldoInicial(saldoInicial);
        p.setDataCriacao(LocalDate.now());

        if(p.getSaldoInicial() > 0) {
            Movimentacao m = new Movimentacao();
            m.setProduct(p);
            m.setTipoMovimento(TipoMovimentacao.SALDO_INICIAL);
            m.setQuantidade(0);
            m.setDataMovimento(LocalDate.now());
            m.setDescricao("Produto Inicializado com Saldo Inicial!");
            m.setDocumento(TipoMovimentacao.ENTRADA);
            movimentacaoRepository.saveAndFlush(m);
        }


        productRepository.saveAndFlush(p);
        return ProductMapper.toResponse(p);
    }

    public ProductResponse att(Long id, @Valid ProductUpdate request) {
        Product product = productRepository.findById(id).orElseThrow(
            () -> new IllegalArgumentException("Product ID not founder" + id));

        ProductMapper.merge(product, request);
        product = productRepository.saveAndFlush(product);
        return ProductMapper.toResponse(product);
    }

    public List<Product> listProducts() {
        return productRepository.findAll();
    }

    @PreAuthorize("hasRole('GERENTE')")
    public ProductResponse lancarSaldoInicial(User user, Long id, @Valid ProductUpdate update, int saldoInicial) {

        Product product = productRepository.findById(id).orElseThrow(
            () -> new RuntimeException("Produto: " + id + " não encontrado"));

        product.setarSaldoInicial(saldoInicial);
        product = productRepository.saveAndFlush(product);
        return ProductMapper.toResponse(product);
    }




}
