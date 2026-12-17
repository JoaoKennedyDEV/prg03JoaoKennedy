/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.service;

/**
 *
 * @author kennedy
 */
import br.com.ifba.infrastructure.exception.ErroDePersistenciaException;
import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.usuario.dao.PerfilIDao;
import br.com.ifba.usuario.dao.PessoaIDao;
import br.com.ifba.usuario.dao.UsuarioIDao;
import br.com.ifba.usuario.entity.Perfil;
import br.com.ifba.usuario.entity.Pessoa;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.exception.UsuarioNaoEncontradoException;
import br.com.ifba.usuario.validar.Validar;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UsuarioService implements UsuarioIService {

    private static final String PERFIL_PADRAO = "OPERADOR";

    private final UsuarioIDao dao;
    private final PessoaIDao pessoaDao;
    private final PerfilIDao perfilDao;

    @Override
    public Usuario save(Usuario usuario) {
        if (usuario == null || usuario.getPessoa() == null) {
            throw new NegocioException("Dados do usuário não informados");
        }
        log.info("Salvando usuário: {}", usuario.getLogin());
        Pessoa pessoa = usuario.getPessoa();

        if (!Validar.nomeValido(pessoa.getNome())) {
            throw new NegocioException("Digite um nome válido (mínimo 8 caracteres)");
        }
        if (!Validar.cpfValido(pessoa.getCpf())) {
            throw new NegocioException("Campo de CPF está incompleto");
        }
        if (!Validar.dataNascimentoValida(pessoa.getDataNascimento())) {
            throw new NegocioException("Data de nascimento está incompleta");
        }
        if (!Validar.telefoneValido(pessoa.getTelefone())) {
            throw new NegocioException("Número de telefone está incompleto");
        }
        if (!Validar.loginValido(usuario.getLogin())) {
            throw new NegocioException("Login incorreto: mínimo de 5 caracteres");
        }
        log.debug("Senha forte: {}", Validar.senhaForte(usuario.getSenha()));
        if (!Validar.senhaForte(usuario.getSenha())) {
            throw new NegocioException("Senha: mínimo de 8 caracteres");
        }
        if (Validar.contemPalavraProibida(usuario.getLogin())) {
            throw new NegocioException("Login contém palavra não permitida");
        }

        try {
            if (dao.existsByLogin(usuario.getLogin())) {
                log.warn("Tentativa de cadastro com login existente: {}", usuario.getLogin());
                throw new NegocioException("Login já existe");
            }
            if (pessoaDao.findByCpf(pessoa.getCpf()) != null) {
                throw new NegocioException("CPF já cadastrado");
            }
            definirPerfilPadrao(usuario);
            Usuario salvo = dao.save(usuario);   // só chega aqui se passou em tudo
            log.info("Usuário cadastrado: {}", salvo.getLogin());
            return salvo;
        } catch (DataAccessException e) {
            log.error("Erro de banco ao salvar usuário", e);
            throw new ErroDePersistenciaException("Erro ao salvar o usuário no banco de dados", e);
        }
    }

    // Todo usuario novo comeca com o perfil OPERADOR (se ele ainda nao tiver perfil)
    private void definirPerfilPadrao(Usuario usuario) {
        if (usuario.getPerfilAtivo() != null) {
            return;
        }
        Perfil operador = perfilDao.findByNome(PERFIL_PADRAO);
        if (operador != null) {
            usuario.adicionarPerfil(operador);
        }
    }

    @Override
    public Usuario update(Usuario usuario) {
        if (usuario == null || usuario.getPessoa() == null) {
            throw new NegocioException("Dados do usuário não informados");
        }
        Pessoa pessoa = usuario.getPessoa();

        if (!Validar.nomeValido(pessoa.getNome())) {
            throw new NegocioException("Digite um nome válido (mínimo 8 caracteres)");
        }
        if (!Validar.dataNascimentoValida(pessoa.getDataNascimento())) {
            throw new NegocioException("Data de nascimento está incompleta");
        }
        if (!Validar.telefoneValido(pessoa.getTelefone())) {
            throw new NegocioException("Número de telefone está incompleto");
        }
        if (!Validar.senhaForte(usuario.getSenha())) {
            throw new NegocioException("Senha: mínimo de 8 caracteres");
        }

        try {
            return dao.save(usuario);
        } catch (DataAccessException e) {
            log.error("Erro de banco ao atualizar usuário", e);
            throw new ErroDePersistenciaException("Erro ao atualizar o usuário no banco de dados", e);
        }
    }

    @Override
    public void delete(Usuario usuario) {
        try {
            dao.delete(usuario);
        } catch (DataAccessException e) {
            log.error("Erro de banco ao remover usuário", e);
            throw new ErroDePersistenciaException(
                    "Não foi possível remover o usuário. Ele pode ter vendas registradas.", e);
        }
    }

    @Override
    public Usuario findById(Long id) {
        try {
            return dao.findById(id).orElse(null);
        } catch (DataAccessException e) {
            throw new ErroDePersistenciaException("Erro ao buscar o usuário", e);
        }
    }

    @Override
    public List<Usuario> findAll() {
        try {
            return dao.findAll();
        } catch (DataAccessException e) {
            throw new ErroDePersistenciaException("Erro ao listar os usuários", e);
        }
    }

    @Override
    public Usuario findByLogin(String login) {
        Usuario usuario;
        try {
            usuario = dao.findByLogin(login);
        } catch (DataAccessException e) {
            throw new ErroDePersistenciaException("Erro ao buscar o usuário", e);
        }
        // O repositório real devolve null quando não acha; a regra de negócio é lançar a exceção
        if (usuario == null) {
            throw new UsuarioNaoEncontradoException(login);
        }
        return usuario;
    }

    @Override
    public List<Usuario> findByNome(String nome) {
        try {
            return dao.findByPessoaNomeContainingIgnoreCase(nome);
        } catch (DataAccessException e) {
            throw new ErroDePersistenciaException("Erro ao buscar usuários pelo nome", e);
        }
    }
}
