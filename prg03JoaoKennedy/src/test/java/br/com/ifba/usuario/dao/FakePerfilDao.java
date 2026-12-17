package br.com.ifba.usuario.dao;

import br.com.ifba.usuario.entity.Perfil;
import java.util.ArrayList;
import java.util.List;

public class FakePerfilDao implements PerfilIDao {

    private final List<Perfil> lista = new ArrayList<>();

    public FakePerfilDao() {
        lista.add(new Perfil("ADMIN", "Administrador do sistema"));
        lista.add(new Perfil("OPERADOR", "Operador de caixa"));
    }

    @Override
    public Perfil findByNome(String nome) {
        return lista.stream()
                .filter(p -> p.getNome().equals(nome))
                .findFirst().orElse(null);
    }

    @Override
    public List<Perfil> findAll() {
        return new ArrayList<>(lista);
    }
}
