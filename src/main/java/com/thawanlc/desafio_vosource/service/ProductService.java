package com.thawanlc.desafio_vosource.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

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
    public ProductResponse saveProduct(@Valid ProductRequest request) {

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
        p.setarSaldoInicial(request.saldoInicial());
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

    public ProductResponse atualizarProduto(Long id, @Valid ProductUpdate request) {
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
    public ProductResponse lancarSaldoInicial(User user, int saldoInicial) {

        if(!Role.GERENTE.equals(user.getRole())) {
            throw new RuntimeException("Sem permissão suficiente.");
        }

        Product product = productRepository.findById(user.getId()).orElseThrow(
            () -> new RuntimeException("Produto: " + user.getId() + " não encontrado"));

        product.setarSaldoInicial(saldoInicial);
        product = productRepository.saveAndFlush(product);
        return ProductMapper.toResponse(product);
    }

    public List<Product> filtrarPorNome(List<Product> product, String nome) {
        return product.stream()
            .filter(p -> p.getNome().toLowerCase().contains(nome.toLowerCase()))
            .collect(Collectors.toList());
    }






}
