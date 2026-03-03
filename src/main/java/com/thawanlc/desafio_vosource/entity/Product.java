package com.thawanlc.desafio_vosource.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "products")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false, unique = true)
    private String codigoBarras;

    @Column(nullable = false)
    private int quantidadeMinima;

    @Column(nullable = false)
    private int saldoInicial;

    @Column(nullable = false)
    private LocalDate dataCriacao;

    @OneToMany(mappedBy = "product")
    private List<Movimentacao> mov;

    @Builder.Default
    private boolean alterado = false;

    
    public void setarSaldoInicial(int valor) {
        if(!alterado) {
            this.saldoInicial = valor;
            alterado = true;
        } else {
            throw new IllegalStateException("Saldo inicial já definido!");
        }
    }

    public List<Movimentacao> getMov() { 

        if (mov == null)
            return new ArrayList<>();

        return mov;
    }
}
