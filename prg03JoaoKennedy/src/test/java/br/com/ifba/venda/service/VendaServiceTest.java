package br.com.ifba.venda.service;

import br.com.ifba.infrastructure.exception.ErroDePersistenciaException;
import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.produto.dao.FakeProdutoDao;
import br.com.ifba.produto.entity.Produto;
import br.com.ifba.usuario.entity.Pessoa;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.venda.dao.FakeFormaPagamentoDao;
import br.com.ifba.venda.dao.FakeVendaDao;
import br.com.ifba.venda.entity.FormaPagamento;
import br.com.ifba.venda.entity.StatusVenda;
import br.com.ifba.venda.entity.Venda;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessResourceFailureException;
import static org.junit.jupiter.api.Assertions.*;

public class VendaServiceTest {

    private FakeVendaDao vendaDao;
    private VendaIService service;
    private Usuario operador;
    private FormaPagamento dinheiro;
    private FormaPagamento pix;

    @BeforeEach
    void setUp() {
        FakeProdutoDao produtoDao = new FakeProdutoDao();
        produtoDao.save(new Produto("P001", "Refrigerante", new BigDecimal("5.50")));
        produtoDao.save(new Produto("P002", "Pão", new BigDecimal("0.80")));
        vendaDao = new FakeVendaDao();
        service = new VendaService(vendaDao, new FakeFormaPagamentoDao(), produtoDao);
        operador = new Usuario(new Pessoa("Joao Kennedy", "12345678901"), "joao123", "senha1234");
        dinheiro = new FormaPagamento("Dinheiro", true);
        pix = new FormaPagamento("Pix", false);
    }

    private void assertValor(String esperado, BigDecimal real) {
        assertEquals(0, new BigDecimal(esperado).compareTo(real), "esperado " + esperado + " mas foi " + real);
    }

    @Test
    void naoDeveIniciarVendaSemOperador() {
        assertThrows(NegocioException.class, () -> service.iniciarVenda(null));
    }

    @Test
    void deveAdicionarProdutoPeloCodigo() {
        Venda venda = service.iniciarVenda(operador);
        service.adicionarProduto(venda, " P001 ", 2);
        assertEquals(1, venda.getItens().size());
        assertValor("11.00", venda.calcularTotal());
    }

    @Test
    void produtoInexistenteDeveLancarNegocioException() {
        Venda venda = service.iniciarVenda(operador);
        NegocioException e = assertThrows(NegocioException.class, () -> service.adicionarProduto(venda, "XXX", 1));
        assertEquals("Produto não encontrado: XXX", e.getMessage());
    }

    @Test
    void codigoVazioDeveLancarNegocioException() {
        Venda venda = service.iniciarVenda(operador);
        assertThrows(NegocioException.class, () -> service.adicionarProduto(venda, "  ", 1));
    }

    @Test
    void removerItemDeveRecalcularOTotal() {
        Venda venda = service.iniciarVenda(operador);
        service.adicionarProduto(venda, "P001", 2);
        service.adicionarProduto(venda, "P002", 5);
        service.removerItem(venda, venda.getItens().get(0));
        assertEquals(1, venda.getItens().size());
        assertValor("4.00", venda.calcularTotal());
    }

    @Test
    void deveFinalizarEGravarAVenda() {
        Venda venda = service.iniciarVenda(operador);
        service.adicionarProduto(venda, "P001", 2);
        Venda salva = service.finalizarVenda(venda, dinheiro, new BigDecimal("20.00"));
        assertNotNull(salva.getId());
        assertEquals(StatusVenda.FINALIZADA, salva.getStatus());
        assertValor("9.00", salva.getPagamento().getTroco());
        assertEquals(1, vendaDao.findAll().size());
    }

    @Test
    void naoDeveFinalizarVendaSemItens() {
        Venda venda = service.iniciarVenda(operador);
        assertThrows(NegocioException.class, () -> service.finalizarVenda(venda, pix, null));
        assertTrue(vendaDao.findAll().isEmpty());
    }

    @Test
    void dinheiroSemValorPagoDeveLancarNegocioException() {
        Venda venda = service.iniciarVenda(operador);
        service.adicionarProduto(venda, "P001", 1);
        NegocioException e = assertThrows(NegocioException.class, () -> service.finalizarVenda(venda, dinheiro, null));
        assertEquals("Informe o valor pago", e.getMessage());
    }

    @Test
    void erroDeBancoDeveVoltarAVendaParaEmAndamento() {
        FakeVendaDao daoComFalha = new FakeVendaDao() {
            @Override
            public Venda save(Venda v) {
                throw new DataAccessResourceFailureException("falha simulada");
            }
        };
        VendaIService s = new VendaService(daoComFalha, new FakeFormaPagamentoDao(), new FakeProdutoDao());
        Venda venda = s.iniciarVenda(operador);
        venda.adicionarItem(new Produto("P001", "Refrigerante", new BigDecimal("5.50")), 1);
        assertThrows(ErroDePersistenciaException.class, () -> s.finalizarVenda(venda, pix, null));
        assertEquals(StatusVenda.EM_ANDAMENTO, venda.getStatus());   // dá para tentar de novo
    }

    @Test
    void deveListarFormasDePagamento() {
        assertEquals(2, service.findAllFormasPagamento().size());
    }
}
