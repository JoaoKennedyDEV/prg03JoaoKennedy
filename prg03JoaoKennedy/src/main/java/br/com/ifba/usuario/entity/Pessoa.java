/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.*;
import lombok.NoArgsConstructor;
/**
 *
 * @author kennedy
 */

@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
@Entity
public class Pessoa extends PersistenceEntity{
    
    @Getter
    @Setter
    private String nome;
    @Getter
    @Setter
    @Column(unique = true)
    @EqualsAndHashCode.Include
    private String cpf;
    @Getter
    @Setter
    private String genero;
    @Getter
    @Setter
    @Column(name = "datanascimento")
    private String dataNascimento;
    @Getter
    @Setter
    private String telefone;
    @Getter
    @Setter
    private String email;
    
    
    public Pessoa(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }
    
}
