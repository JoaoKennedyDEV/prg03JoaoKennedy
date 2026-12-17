/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.produto.dao;

import br.com.ifba.produto.entity.Produto;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author kennedy
 */

public interface ProdutoIDao {
    Produto save(Produto produto);
    void delete(Produto produto);
    Optional<Produto> findById(Long id);
    List<Produto> findAll();
    Produto findByCodigo(String codigo);
    boolean existsByCodigo(String codigo);
    List<Produto> findByNomeContainingIgnoreCase(String nome);
}
