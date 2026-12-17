/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.produto.repository;

import br.com.ifba.produto.dao.ProdutoIDao;
import br.com.ifba.produto.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author kennedy
 */

public interface ProdutoRepository extends JpaRepository<Produto, Long>, ProdutoIDao {
}
