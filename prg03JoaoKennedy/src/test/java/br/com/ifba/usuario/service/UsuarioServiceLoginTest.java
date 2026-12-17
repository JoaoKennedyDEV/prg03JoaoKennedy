/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.service;


import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.usuario.dao.FakePerfilDao;
import br.com.ifba.usuario.dao.FakePessoaDao;
import br.com.ifba.usuario.dao.FakeUsuarioDao;
import br.com.ifba.usuario.entity.Pessoa;
import br.com.ifba.usuario.entity.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/**
 *
 * @author kennedy
 */
public class UsuarioServiceLoginTest {
     private UsuarioIService service;

    @BeforeEach
    void setUp() {
        service = new UsuarioService(new FakeUsuarioDao(), new FakePessoaDao(), new FakePerfilDao());
    }

    private Usuario usuario(String nome, String cpf, String login) {
        Pessoa p = new Pessoa(nome, cpf);
        p.setDataNascimento("01012000");
        p.setTelefone("75999999999");
        return new Usuario(p, login, "senha1234");
    }

    @Test
    void naoDeveAceitarLoginJaExistente() {
        service.save(usuario("Joao Kennedy", "12345678901", "joao123"));
        Usuario outro = usuario("Maria Souza", "10987654321", "joao123");
        NegocioException e = assertThrows(NegocioException.class, () -> service.save(outro));
        assertEquals("Login já existe", e.getMessage());
    }

    @Test
    void deveAceitarLoginDiferente() {
        service.save(usuario("Joao Kennedy", "12345678901", "joao123"));
        Usuario outro = usuario("Maria Souza", "10987654321", "maria123");
        assertNotNull(service.save(outro).getId());
    }
}
