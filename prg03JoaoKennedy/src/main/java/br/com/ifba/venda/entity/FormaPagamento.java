/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.venda.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.*;
import lombok.*;

/**
 *
 * @author kennedy
 */

@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
@Entity
@Table(name = "forma_pagamento")
public class FormaPagamento extends PersistenceEntity {

    @EqualsAndHashCode.Include
    @Column(unique = true, nullable = false)
    private String nome;

    @Column(name = "aceita_troco", nullable = false)
    private boolean aceitaTroco;

    public FormaPagamento(String nome, boolean aceitaTroco) {
        this.nome = nome;
        this.aceitaTroco = aceitaTroco;
    }
}
