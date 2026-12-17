/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.produto.controller;

import br.com.ifba.produto.entity.Categoria;
import br.com.ifba.produto.entity.Produto;
import br.com.ifba.produto.service.ProdutoIService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

/**
 *
 * @author kennedy
 */

@Controller
@RequiredArgsConstructor
public class ProdutoController implements ProdutoIController {

    private final ProdutoIService service;

    @Override
    public Produto save(Produto produto) {
        return service.save(produto);
    }

    @Override
    public Produto update(Produto produto) {
        return service.update(produto);
    }

    @Override
    public void delete(Produto produto) {
        service.delete(produto);
    }

    @Override
    public Produto findById(Long id) {
        return service.findById(id);
    }

    @Override
    public Produto findByCodigo(String codigo) {
        return service.findByCodigo(codigo);
    }

    @Override
    public List<Produto> findAll() {
        return service.findAll();
    }

    @Override
    public List<Produto> findByNome(String nome) {
        return service.findByNome(nome);
    }

    @Override
    public List<Categoria> findAllCategorias() {
        return service.findAllCategorias();
    }
}
