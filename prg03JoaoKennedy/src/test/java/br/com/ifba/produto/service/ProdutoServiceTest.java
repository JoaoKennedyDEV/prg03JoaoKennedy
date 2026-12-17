package br.com.ifba.produto.service;

import br.com.ifba.infrastructure.exception.ErroDePersistenciaException;
import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.produto.dao.FakeCategoriaDao;
import br.com.ifba.produto.dao.FakeProdutoDao;
import br.com.ifba.produto.dao.ProdutoIDao;
import br.com.ifba.produto.entity.Produto;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import static org.junit.jupiter.api.Assertions.*;

public class ProdutoServiceTest {

    private ProdutoIService service;

    @BeforeEach
    void setUp() {
        service = new ProdutoService(new FakeProdutoDao(), new FakeCategoriaDao());
    }

    private Produto produto(String codigo, String nome, String preco) {
        return new Produto(codigo, nome, new BigDecimal(preco));
    }

    @Test
    void deveCadastrarProdutoValido() {
        Produto salvo = service.save(produto("P001", "Refrigerante", "5.5"));
        assertNotNull(salvo.getId());
        assertEquals(0, new BigDecimal("5.50").compareTo(salvo.getPreco()));
        assertEquals(2, salvo.getPreco().scale());
    }

    @Test
    void naoDeveAceitarCodigoCurto() {
        NegocioException e = assertThrows(NegocioException.class,
                () -> service.save(produto("P", "Refrigerante", "5.50")));
        assertEquals("Código inválido: mínimo de 2 caracteres", e.getMessage());
    }

    @Test
    void naoDeveAceitarNomeVazio() {
        assertThrows(NegocioException.class, () -> service.save(produto("P001", " ", "5.50")));
    }

    @Test
    void naoDeveAceitarPrecoZeroOuNegativo() {
        assertThrows(NegocioException.class, () -> service.save(produto("P001", "Suco", "0")));
        assertThrows(NegocioException.class, () -> service.save(produto("P002", "Suco", "-1")));
    }

    @Test
    void naoDeveAceitarCodigoRepetido() {
        service.save(produto("P001", "Refrigerante", "5.50"));
        NegocioException e = assertThrows(NegocioException.class,
                () -> service.save(produto("P001", "Suco", "4.00")));
        assertEquals("Já existe um produto com este código", e.getMessage());
    }

    @Test
    void deveAtualizarNomeEPreco() {
        Produto salvo = service.save(produto("P001", "Refrigerante", "5.50"));
        salvo.setNome("Refrigerante 2L");
        salvo.setPreco(new BigDecimal("9.99"));
        service.update(salvo);
        assertEquals(1, service.findAll().size());
        assertEquals("Refrigerante 2L", service.findById(salvo.getId()).getNome());
    }

    @Test
    void deveBuscarPeloNomeSemDiferenciarMaiusculas() {
        service.save(produto("P001", "Refrigerante", "5.50"));
        service.save(produto("P002", "Pão", "0.80"));
        assertEquals(1, service.findByNome("REFRI").size());
    }

    @Test
    void deveListarCategorias() {
        assertEquals(2, service.findAllCategorias().size());
    }

    @Test
    void remocaoComVendaVinculadaDeveVirarErroDePersistencia() {
        // o banco real recusa apagar produto usado em item_venda (chave estrangeira)
        ProdutoIDao daoComFalha = new FakeProdutoDao() {
            @Override
            public void delete(Produto p) {
                throw new DataIntegrityViolationException("fk");
            }
        };
        ProdutoIService s = new ProdutoService(daoComFalha, new FakeCategoriaDao());
        Produto p = s.save(produto("P001", "Refrigerante", "5.50"));
        assertThrows(ErroDePersistenciaException.class, () -> s.delete(p));
    }
}
