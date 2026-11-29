/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.usuario.dao;

import br.com.ifba.usuario.entity.Pessoa;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author kennedy
 */
public interface PessoaIDao {
    Pessoa findByCpf(String cpf);
    Pessoa save (Pessoa usuario);
    void delete (Pessoa usuario);
    Optional<Pessoa> findById(Long id);
    List<Pessoa> findAll();
   
}