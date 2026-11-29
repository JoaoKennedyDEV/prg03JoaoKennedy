/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.usuario.repository;

import br.com.ifba.usuario.dao.PessoaIDao;
import br.com.ifba.usuario.entity.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author kennedy
 */
public interface PessoaRepository extends JpaRepository<Pessoa, Long>, PessoaIDao {
    
}
