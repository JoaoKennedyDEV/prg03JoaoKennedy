/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.produto.repository;

import br.com.ifba.produto.dao.CategoriaIDao;
import br.com.ifba.produto.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author kennedy
 */

public interface CategoriaRepository extends JpaRepository<Categoria, Long>, CategoriaIDao {
}
