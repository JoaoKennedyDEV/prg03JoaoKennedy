/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.venda.controller;

import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.venda.entity.FormaPagamento;
import br.com.ifba.venda.entity.ItemVenda;
import br.com.ifba.venda.entity.Venda;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author kennedy
 */

public interface VendaIController {

    Venda iniciarVenda(Usuario operador);

    void adicionarProduto(Venda venda, String codigoProduto, int quantidade);

    void removerItem(Venda venda, ItemVenda item);

    Venda finalizarVenda(Venda venda, FormaPagamento forma, BigDecimal valorPago);

    List<FormaPagamento> findAllFormasPagamento();
}
