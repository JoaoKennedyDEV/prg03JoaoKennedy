package br.com.ifba.venda.entity;

import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.produto.entity.Produto;
import br.com.ifba.usuario.entity.Pessoa;
import br.com.ifba.usuario.entity.Usuario;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VendaTest {

    private Venda venda;
    private Produto refri;
    private Produto pao;
    private FormaPagamento dinheiro;
    private FormaPagamento pix;

    @BeforeEach
    void setUp() {
        Usuario operador = new Usuario(new Pessoa("Joao Kennedy", "12345678901"), "joao123", "senha1234");
        venda = new Venda(operador);
        refri = new Produto("P001", "Refrigerante", new BigDecimal("5.50"));
        pao = new Produto("P002", "Pão", new BigDecimal("0.80"));
        dinheiro = new FormaPagamento("Dinheiro", true);
        pix = new FormaPagamento("Pix", false);
    }

    private void assertValor(String esperado, BigDecimal real) {
        assertEquals(0, new BigDecimal(esperado).compareTo(real), "esperado " + esperado + " mas foi " + real);
    }

    @Test
    void vendaNovaComecaEmAndamentoESemItens() {
        assertEquals(StatusVenda.EM_ANDAMENTO, venda.getStatus());
        assertTrue(venda.getItens().isEmpty());
        assertValor("0", venda.getTotal());
    }

    @Test
    void deveCalcularTotalComVariosProdutos() {
        venda.adicionarItem(refri, 2);   // 11.00
        venda.adicionarItem(pao, 5);     //  4.00
        assertEquals(2, venda.getItens().size());
        assertValor("15.00", venda.calcularTotal());
        assertValor("15.00", venda.getTotal());
    }

    @Test
    void mesmoProdutoDuasVezesSomaAQuantidade() {
        venda.adicionarItem(refri, 1);
        venda.adicionarItem(refri, 2);
        assertEquals(1, venda.getItens().size());
        assertEquals(3, venda.getItens().get(0).getQuantidade());
        assertValor("16.50", venda.calcularTotal());
    }

    @Test
    void itemGuardaOPrecoDoMomentoDaVenda() {
        venda.adicionarItem(refri, 1);
        refri.setPreco(new BigDecimal("9.00"));   // preço do produto muda depois
        assertValor("5.50", venda.getItens().get(0).getPrecoUnitario());
    }

    @Test
    void naoDeveAceitarQuantidadeInvalidaOuProdutoNulo() {
        assertThrows(NegocioException.class, () -> venda.adicionarItem(refri, 0));
        assertThrows(NegocioException.class, () -> venda.adicionarItem(refri, -2));
        assertThrows(NegocioException.class, () -> venda.adicionarItem(null, 1));
    }

    @Test
    void dinheiroMaiorQueOTotalGeraTroco() {
        venda.adicionarItem(refri, 2);   // 11.00
        venda.registrarPagamento(dinheiro, new BigDecimal("20.00"));
        assertValor("20.00", venda.getPagamento().getValorPago());
        assertValor("9.00", venda.getPagamento().getTroco());
    }

    @Test
    void pixPagaExatamenteOTotalSemTroco() {
        venda.adicionarItem(refri, 2);
        venda.registrarPagamento(pix, new BigDecimal("100.00"));   // valor digitado é ignorado
        assertValor("11.00", venda.getPagamento().getValorPago());
        assertValor("0", venda.getPagamento().getTroco());
    }

    @Test
    void dinheiroInsuficienteDeveFalhar() {
        venda.adicionarItem(refri, 2);
        NegocioException e = assertThrows(NegocioException.class,
                () -> venda.registrarPagamento(dinheiro, new BigDecimal("10.00")));
        assertEquals("O valor pago é menor que o total da venda", e.getMessage());
    }

    @Test
    void naoPagaVendaVaziaNemSemForma() {
        assertThrows(NegocioException.class, () -> venda.registrarPagamento(dinheiro, BigDecimal.TEN));
        venda.adicionarItem(refri, 1);
        assertThrows(NegocioException.class, () -> venda.registrarPagamento(null, BigDecimal.TEN));
    }

    @Test
    void removerItemDeveRecalcularOTotal() {
        venda.adicionarItem(refri, 2);   // 11.00
        venda.adicionarItem(pao, 5);     //  4.00
        venda.removerItem(venda.getItens().get(0));
        assertEquals(1, venda.getItens().size());
        assertValor("4.00", venda.getTotal());
    }

    @Test
    void dinheiroSemValorPagoDeveFalhar() {
        venda.adicionarItem(refri, 1);
        NegocioException e = assertThrows(NegocioException.class, () -> venda.registrarPagamento(dinheiro, null));
        assertEquals("Informe o valor pago", e.getMessage());
    }

    @Test
    void naoFinalizaSemPagamento() {
        venda.adicionarItem(refri, 1);
        assertThrows(NegocioException.class, () -> venda.finalizar());
    }

    @Test
    void finalizarFechaAVendaEImpedeNovasAlteracoes() {
        venda.adicionarItem(refri, 1);
        venda.registrarPagamento(pix, null);
        venda.finalizar();
        assertEquals(StatusVenda.FINALIZADA, venda.getStatus());
        assertValor("5.50", venda.getTotal());
        assertThrows(NegocioException.class, () -> venda.adicionarItem(pao, 1));
        assertThrows(NegocioException.class, () -> venda.finalizar());
    }
}
