package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    ClienteNaoAssinante clienteComum;
    ClienteAssinante clientePremium;

    @BeforeEach
    void setUp() {
        clienteComum = new ClienteNaoAssinante();
        clientePremium = new ClienteAssinante();
    }

    @Test
    void deveRetornarCashbackClienteNaoAssinante() {
        clienteComum.setValorCompra(1000.0);
        assertEquals(20.0, clienteComum.calcularCashback());
    }

    @Test
    void deveRetornarInformacoesClienteNaoAssinante() {
        clienteComum.setNome("João");
        clienteComum.setValorCompra(100.0);
        assertEquals("Cliente Comum{nome='João', valorCompra=100.0, cashback=R$2,00}",
                clienteComum.getStatusCashback());
    }

    @Test
    void deveRetornarCashbackClienteAssinante() {
        clientePremium.setValorCompra(1000.0);
        assertEquals(100.0, clientePremium.calcularCashback());
    }

    @Test
    void deveRetornarInformacoesClienteAssinante() {
        clientePremium.setNome("Maria");
        clientePremium.setValorCompra(200.0);
        assertEquals("Cliente Assinante Premium{nome='Maria', valorCompra=200.0, cashback=R$20,00}",
                clientePremium.getStatusCashback());
    }

    @Test
    void deveRetornarTipoClienteAssinante() {
        assertEquals("Cliente Assinante Premium", clientePremium.getTipo());
    }

    @Test
    void deveRetornarTipoClienteNaoAssinante() {
        assertEquals("Cliente Comum", clienteComum.getTipo());
    }
}