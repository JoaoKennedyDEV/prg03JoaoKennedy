/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.venda.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.*;

/**
 *
 * @author kennedy
 */

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "pagamento")
public class Pagamento extends PersistenceEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "forma_pagamento_id")
    private FormaPagamento formaPagamento;

    @Column(name = "valor_pago", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorPago;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal troco;

    public Pagamento(FormaPagamento formaPagamento, BigDecimal valorPago, BigDecimal troco) {
        this.formaPagamento = formaPagamento;
        this.valorPago = valorPago;
        this.troco = troco;
    }
}
