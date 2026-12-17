/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.produto.entity;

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
@Table(name = "categoria")
public class Categoria extends PersistenceEntity {

    @EqualsAndHashCode.Include
    @Column(unique = true, nullable = false)
    private String nome;

    public Categoria(String nome) {
        this.nome = nome;
    }
}
