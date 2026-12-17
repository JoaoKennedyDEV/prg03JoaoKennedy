/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.venda.service;

import br.com.ifba.infrastructure.exception.ErroDePersistenciaException;
import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.produto.dao.ProdutoIDao;
import br.com.ifba.produto.entity.Produto;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.venda.dao.FormaPagamentoIDao;
import br.com.ifba.venda.dao.VendaIDao;
import br.com.ifba.venda.entity.FormaPagamento;
import br.com.ifba.venda.entity.ItemVenda;
import br.com.ifba.venda.entity.StatusVenda;
import br.com.ifba.venda.entity.Venda;
import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

/**
 *
 * @author kennedy
 */

@Service
@RequiredArgsConstructor
@Slf4j
public class VendaService implements VendaIService {

    private final VendaIDao dao;
    private final FormaPagamentoIDao formaPagamentoDao;
    private final ProdutoIDao produtoDao;

    @Override
    public Venda iniciarVenda(Usuario operador) {
        if (operador == null) {
            throw new NegocioException("Operador não informado");
        }
        return new Venda(operador);
    }

    @Override
    public void adicionarProduto(Venda venda, String codigoProduto, int quantidade) {
        if (venda == null) {
            throw new NegocioException("Nenhuma venda em andamento");
        }
        if (codigoProduto == null || codigoProduto.isBlank()) {
            throw new NegocioException("Informe o código do produto");
        }
        String codigo = codigoProduto.trim();
        Produto produto;
        try {
            produto = produtoDao.findByCodigo(codigo);
        } catch (DataAccessException e) {
            log.error("Erro de banco ao buscar produto", e);
            throw new ErroDePersistenciaException("Erro ao buscar o produto", e);
        }
        if (produto == null) {
            throw new NegocioException("Produto não encontrado: " + codigo);
        }
        venda.adicionarItem(produto, quantidade);
    }

    @Override
    public void removerItem(Venda venda, ItemVenda item) {
        if (venda == null || item == null) {
            throw new NegocioException("Selecione um item da venda");
        }
        venda.removerItem(item);
    }

    @Override
    public Venda finalizarVenda(Venda venda, FormaPagamento forma, BigDecimal valorPago) {
        if (venda == null) {
            throw new NegocioException("Nenhuma venda em andamento");
        }
        venda.registrarPagamento(forma, valorPago);
        venda.finalizar();
        try {
            Venda salva = dao.save(venda);
            log.info("Venda finalizada: total {}", salva.getTotal());
            return salva;
        } catch (DataAccessException e) {
            venda.setStatus(StatusVenda.EM_ANDAMENTO);
            log.error("Erro de banco ao salvar venda", e);
            throw new ErroDePersistenciaException("Erro ao salvar a venda no banco de dados", e);
        }
    }

    @Override
    public List<FormaPagamento> findAllFormasPagamento() {
        try {
            return formaPagamentoDao.findAll();
        } catch (DataAccessException e) {
            throw new ErroDePersistenciaException("Erro ao listar as formas de pagamento", e);
        }
    }
}
