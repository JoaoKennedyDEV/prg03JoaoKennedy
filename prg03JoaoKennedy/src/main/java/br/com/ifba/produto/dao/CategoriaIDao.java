/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.produto.dao;

import br.com.ifba.produto.entity.Categoria;
import java.util.List;

/**
 *
 * @author kennedy
 */

public interface CategoriaIDao {
    List<Categoria> findAllByOrderByNomeAsc();
}
