/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.venda.controller;

import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.venda.entity.FormaPagamento;
import br.com.ifba.venda.entity.ItemVenda;
import br.com.ifba.venda.entity.Venda;
import br.com.ifba.venda.service.VendaIService;
import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

/**
 *
 * @author kennedy
 */

@Controller
@RequiredArgsConstructor
public class VendaController implements VendaIController {

    private final VendaIService service;

    @Override
    public Venda iniciarVenda(Usuario operador) {
        return service.iniciarVenda(operador);
    }

    @Override
    public void adicionarProduto(Venda venda, String codigoProduto, int quantidade) {
        service.adicionarProduto(venda, codigoProduto, quantidade);
    }

    @Override
    public void removerItem(Venda venda, ItemVenda item) {
        service.removerItem(venda, item);
    }

    @Override
    public Venda finalizarVenda(Venda venda, FormaPagamento forma, BigDecimal valorPago) {
        return service.finalizarVenda(venda, forma, valorPago);
    }

    @Override
    public List<FormaPagamento> findAllFormasPagamento() {
        return service.findAllFormasPagamento();
    }
}
