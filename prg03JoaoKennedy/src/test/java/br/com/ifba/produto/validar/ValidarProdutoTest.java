package br.com.ifba.produto.validar;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidarProdutoTest {

    @Test
    void codigoENomeExigemDoisCaracteres() {
        assertTrue(ValidarProduto.codigoValido("P1"));
        assertFalse(ValidarProduto.codigoValido("P"));
        assertFalse(ValidarProduto.codigoValido(null));
        assertTrue(ValidarProduto.nomeValido("Pão"));
        assertFalse(ValidarProduto.nomeValido("  "));
    }

    @Test
    void precoPrecisaSerMaiorQueZero() {
        assertTrue(ValidarProduto.precoValido(new BigDecimal("0.01")));
        assertFalse(ValidarProduto.precoValido(BigDecimal.ZERO));
        assertFalse(ValidarProduto.precoValido(null));
    }
}
