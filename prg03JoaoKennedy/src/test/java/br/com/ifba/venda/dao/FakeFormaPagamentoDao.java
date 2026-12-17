package br.com.ifba.venda.dao;

import br.com.ifba.venda.entity.FormaPagamento;
import java.util.ArrayList;
import java.util.List;

public class FakeFormaPagamentoDao implements FormaPagamentoIDao {

    @Override
    public List<FormaPagamento> findAll() {
        List<FormaPagamento> lista = new ArrayList<>();
        lista.add(new FormaPagamento("Dinheiro", true));
        lista.add(new FormaPagamento("Pix", false));
        return lista;
    }
}
