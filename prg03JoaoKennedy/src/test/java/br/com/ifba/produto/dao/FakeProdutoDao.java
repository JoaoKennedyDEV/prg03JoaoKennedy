package br.com.ifba.produto.dao;

import br.com.ifba.produto.entity.Produto;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.springframework.test.util.ReflectionTestUtils;

public class FakeProdutoDao implements ProdutoIDao {

    private final List<Produto> lista = new ArrayList<>();
    private long proximoId = 1;

    @Override
    public Produto save(Produto p) {
        if (p.getId() == null) {
            ReflectionTestUtils.setField(p, "id", proximoId++);
        }
        if (!lista.contains(p)) {
            lista.add(p);
        }
        return p;
    }

    @Override
    public void delete(Produto p) {
        lista.remove(p);
    }

    @Override
    public Optional<Produto> findById(Long id) {
        return lista.stream().filter(p -> Objects.equals(p.getId(), id)).findFirst();
    }

    @Override
    public List<Produto> findAll() {
        return new ArrayList<>(lista);
    }

    @Override
    public Produto findByCodigo(String codigo) {
        return lista.stream().filter(p -> p.getCodigo().equals(codigo)).findFirst().orElse(null);
    }

    @Override
    public boolean existsByCodigo(String codigo) {
        return lista.stream().anyMatch(p -> p.getCodigo().equals(codigo));
    }

    @Override
    public List<Produto> findByNomeContainingIgnoreCase(String nome) {
        List<Produto> r = new ArrayList<>();
        for (Produto p : lista) {
            if (p.getNome().toLowerCase().contains(nome.toLowerCase())) {
                r.add(p);
            }
        }
        return r;
    }
}
