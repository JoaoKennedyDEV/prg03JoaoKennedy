package br.com.ifba.usuario.service;

import br.com.ifba.infrastructure.exception.ErroDePersistenciaException;
import br.com.ifba.usuario.dao.FakePerfilDao;
import br.com.ifba.usuario.dao.FakePessoaDao;
import br.com.ifba.usuario.dao.FakeUsuarioDao;
import br.com.ifba.usuario.entity.Pessoa;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.exception.UsuarioNaoEncontradoException;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessResourceFailureException;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioServiceCorrecoesTest {

    private Usuario usuario() {
        Pessoa p = new Pessoa("Joao Kennedy", "12345678901");
        p.setDataNascimento("01012000");
        p.setTelefone("75999999999");
        return new Usuario(p, "joao123", "senha1234");
    }

    @Test
    void loginInexistenteDeveLancarUsuarioNaoEncontrado() {
        UsuarioIService service = new UsuarioService(new FakeUsuarioDao(), new FakePessoaDao(), new FakePerfilDao());
        assertThrows(UsuarioNaoEncontradoException.class, () -> service.findByLogin("ninguem"));
    }

    @Test
    void novoUsuarioDeveComecarComPerfilOperador() {
        UsuarioIService service = new UsuarioService(new FakeUsuarioDao(), new FakePessoaDao(), new FakePerfilDao());
        Usuario salvo = service.save(usuario());
        assertNotNull(salvo.getPerfilAtivo());
        assertEquals("OPERADOR", salvo.getPerfilAtivo().getNome());
    }

    @Test
    void erroDeBancoDeveVirarErroDePersistencia() {
        FakeUsuarioDao daoComFalha = new FakeUsuarioDao() {
            @Override
            public Usuario save(Usuario u) {
                throw new DataAccessResourceFailureException("falha simulada");
            }
        };
        UsuarioIService service = new UsuarioService(daoComFalha, new FakePessoaDao(), new FakePerfilDao());
        assertThrows(ErroDePersistenciaException.class, () -> service.save(usuario()));
    }

    @Test
    void saveComUsuarioNuloDeveLancarNegocioException() {
        UsuarioIService service = new UsuarioService(new FakeUsuarioDao(), new FakePessoaDao(), new FakePerfilDao());
        assertThrows(br.com.ifba.infrastructure.exception.NegocioException.class, () -> service.save(null));
    }
}
