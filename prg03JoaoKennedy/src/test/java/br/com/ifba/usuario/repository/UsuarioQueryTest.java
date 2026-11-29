/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.repository;
import br.com.ifba.usuario.entity.Pessoa;
import br.com.ifba.usuario.entity.Status;
import br.com.ifba.usuario.entity.Usuario;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author kennedy
 */

@DataJpaTest
@TestPropertySource(properties = {
    "spring.flyway.enabled=false",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
public class UsuarioQueryTest {
    @Autowired
    private UsuarioRepository repo;

    private void salvar(String nome, String cpf, String login, Status status) {
        Usuario u = new Usuario(new Pessoa(nome, cpf), login, "senha1234");
        u.setStatus(status);
        repo.saveAndFlush(u);    }

    @Test
    void deveFiltrarPorStatusENomeOrdenado() {
        salvar("Carlos Silva", "11111111111", "carlos1", Status.ATIVO);
        salvar("Ana Silva", "22222222222", "ana12345", Status.ATIVO);
        salvar("Bruno Silva", "33333333333", "bruno123", Status.INATIVO);
        salvar("Davi Souza", "44444444444", "davi1234", Status.ATIVO);

        List<Usuario> r = repo.buscarPorStatusENome(Status.ATIVO, "silva");

        assertEquals(2, r.size());
        assertEquals("Ana Silva", r.get(0).getPessoa().getNome());
        assertEquals("Carlos Silva", r.get(1).getPessoa().getNome());
    }
}
