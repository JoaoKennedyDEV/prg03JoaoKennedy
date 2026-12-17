package br.com.ifba.produto.dao;

import br.com.ifba.produto.entity.Categoria;
import java.util.ArrayList;
import java.util.List;

public class FakeCategoriaDao implements CategoriaIDao {

    @Override
    public List<Categoria> findAllByOrderByNomeAsc() {
        List<Categoria> lista = new ArrayList<>();
        lista.add(new Categoria("Alimentos"));
        lista.add(new Categoria("Bebidas"));
        return lista;
    }
}
