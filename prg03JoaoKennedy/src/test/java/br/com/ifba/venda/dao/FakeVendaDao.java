package br.com.ifba.venda.dao;

import br.com.ifba.venda.entity.Venda;
import java.util.ArrayList;
import java.util.List;
import org.springframework.test.util.ReflectionTestUtils;

public class FakeVendaDao implements VendaIDao {

    private final List<Venda> lista = new ArrayList<>();
    private long proximoId = 1;

    @Override
    public Venda save(Venda venda) {
        if (venda.getId() == null) {
            ReflectionTestUtils.setField(venda, "id", proximoId++);
        }
        if (!lista.contains(venda)) {
            lista.add(venda);
        }
        return venda;
    }

    @Override
    public List<Venda> findAll() {
        return new ArrayList<>(lista);
    }
}
