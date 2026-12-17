/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.produto.service;

import br.com.ifba.produto.entity.Categoria;
import br.com.ifba.produto.entity.Produto;
import java.util.List;

/**
 *
 * @author kennedy
 */

public interface ProdutoIService {

    Produto save(Produto produto);

    Produto update(Produto produto);

    void delete(Produto produto);

    Produto findById(Long id);

    Produto findByCodigo(String codigo);

    List<Produto> findAll();

    List<Produto> findByNome(String nome);

    List<Categoria> findAllCategorias();
}
