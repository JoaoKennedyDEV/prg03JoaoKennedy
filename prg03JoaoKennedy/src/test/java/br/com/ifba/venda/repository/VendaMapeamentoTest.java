package br.com.ifba.venda.repository;

import br.com.ifba.produto.entity.Categoria;
import br.com.ifba.produto.entity.Produto;
import br.com.ifba.produto.repository.CategoriaRepository;
import br.com.ifba.produto.repository.ProdutoRepository;
import br.com.ifba.usuario.entity.Perfil;
import br.com.ifba.usuario.entity.Pessoa;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.repository.PerfilRepository;
import br.com.ifba.usuario.repository.UsuarioRepository;
import br.com.ifba.venda.entity.FormaPagamento;
import br.com.ifba.venda.entity.StatusVenda;
import br.com.ifba.venda.entity.Venda;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Prova que TODOS os relacionamentos do modelo mapeiam e gravam no banco (H2 em memória):
 * Usuario-Pessoa, Usuario-Perfil (N:N e ativo), Venda-Usuario, Venda-ItemVenda,
 * ItemVenda-Produto, Produto-Categoria, Venda-Pagamento e Pagamento-FormaPagamento.
 */
@DataJpaTest
@TestPropertySource(properties = {
    "spring.flyway.enabled=false",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
public class VendaMapeamentoTest {

    @Autowired
    private UsuarioRepository usuarioRepo;
    @Autowired
    private PerfilRepository perfilRepo;
    @Autowired
    private CategoriaRepository categoriaRepo;
    @Autowired
    private ProdutoRepository produtoRepo;
    @Autowired
    private FormaPagamentoRepository formaRepo;
    @Autowired
    private VendaRepository vendaRepo;

    @Test
    void devePersistirVendaCompletaComTodosOsRelacionamentos() {
        Perfil operador = perfilRepo.saveAndFlush(new Perfil("OPERADOR", "Operador de caixa"));
        Usuario usuario = new Usuario(new Pessoa("Joao Kennedy", "12345678901"), "joao123", "senha1234", operador);
        usuarioRepo.saveAndFlush(usuario);

        Categoria bebidas = categoriaRepo.saveAndFlush(new Categoria("Bebidas"));
        Produto refri = new Produto("P001", "Refrigerante", new BigDecimal("5.50"));
        refri.setCategoria(bebidas);
        produtoRepo.saveAndFlush(refri);

        FormaPagamento dinheiro = formaRepo.saveAndFlush(new FormaPagamento("Dinheiro", true));

        Venda venda = new Venda(usuario);
        venda.adicionarItem(refri, 2);
        venda.registrarPagamento(dinheiro, new BigDecimal("20.00"));
        venda.finalizar();
        Venda salva = vendaRepo.saveAndFlush(venda);

        assertNotNull(salva.getId());
        assertNotNull(salva.getPagamento().getId());
        assertNotNull(salva.getItens().get(0).getId());
        assertEquals(StatusVenda.FINALIZADA, salva.getStatus());
        assertEquals(1, vendaRepo.findAll().size());
        assertEquals("OPERADOR", usuarioRepo.findByLogin("joao123").getPerfilAtivo().getNome());
    }
}
