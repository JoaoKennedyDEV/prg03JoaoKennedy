package br.com.ifba.produto.util;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MoedaTest {

    @Test
    void deveFormatarComVirgula() {
        assertEquals("R$ 5,50", Moeda.formatar(new BigDecimal("5.5")));
        assertEquals("R$ 0,00", Moeda.formatar(null));
    }

    @Test
    void deveConverterVariosFormatos() {
        assertEquals(new BigDecimal("5.50"), Moeda.converter("5,50"));
        assertEquals(new BigDecimal("5.50"), Moeda.converter("5.50"));
        assertEquals(new BigDecimal("5.50"), Moeda.converter("R$ 5,50"));
        assertEquals(new BigDecimal("1250.90"), Moeda.converter("1.250,90"));
        assertEquals(new BigDecimal("3.00"), Moeda.converter("3"));
    }

    @Test
    void textoInvalidoDeveDevolverNull() {
        assertNull(Moeda.converter("abc"));
        assertNull(Moeda.converter(""));
        assertNull(Moeda.converter(null));
    }
}
