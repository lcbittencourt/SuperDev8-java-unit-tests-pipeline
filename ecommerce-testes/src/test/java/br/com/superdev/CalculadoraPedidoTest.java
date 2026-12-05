package br.com.superdev;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraPedidoTest {
    @Test
    void deveCalcularSubtotalQuandoPrecoDezEQuantidadeTres(){
        // O que são os 3 AAA dos testes?
        // Arrange: Preparar e organizar o cenario de teste
        CalculadoraPedido calculadora = new CalculadoraPedido();

        // Act: Executar o cenário de teste
        double subtotal = calculadora.calcularSubTotal(10.00, 3);

        // Assert: Verificar o resultado do cenário de teste
        assertEquals(30.00, subtotal, 0.001);
    }

    @Test
    void deveCalcularSubtotalQuandoPrecoDozeCinquentaQuantidadeTres(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double subtotal = calculadora.calcularSubTotal(12.50, 3);
        assertEquals(37.50, subtotal, 0.001);
    }

    /*
    * Criar 3 cenários de teste para calcularDesconto (fazer commit e push)
    * Criar calculadoraValorFinal
    *
     */

    @Test
    void deveCalcularDescontoDezParaCinquenta(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double desconto = calculadora.calcularDesconto(50, 10);
        assertEquals(5, desconto, 0.001);
    }

    @Test
    void deveCalcularDescontoQuinzeParaSessenta(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double desconto = calculadora.calcularDesconto(60, 15);
        assertEquals(9, desconto, 0.001);
    }

    @Test
    void deveCalcularDescontoVinteParaOitenta(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double desconto = calculadora.calcularDesconto(80, 20);
        assertEquals(16, desconto, 0.001);
    }

    @Test
    void deveCalcularDezPorCentoEmTresUnidades(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double resultado = calculadora.calcularValorFinal(10.00, 3, 10);
        assertEquals(27.00, resultado, 0.001);
    }

    @Test
    void deveCalcularVinteECincoPorCentoEmQuatroUnidades(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double resultado = calculadora.calcularValorFinal(25.00, 4, 25);
        assertEquals(75.00, resultado, 0.001);
    }

    @Test
    void quantidadeOitoNaoDeveReceberBonusPorVolume(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double resultado = calculadora.calcularValorFinal(12.50, 8, 15);
        assertEquals(85.00, resultado, 0.001);
    }

    @Test
    void noveUnidadesNaoDevemReceberBonusPorVolume(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double resultado = calculadora.calcularValorFinal(10.00, 9, 10);
        assertEquals(81.00, resultado, 0.001);
    }

    @Test
    void dezUnidadesDevemReceberBonusPorVolume(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double resultado = calculadora.calcularValorFinal(10.00, 10, 10);
        assertEquals(85.00, resultado, 0.001);
    }

    @Test
    void descontoDeCinquentaPorCentoDeveSerAplicado(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double resultado = calculadora.calcularValorFinal(20.00, 5, 50);
        assertEquals(50.00, resultado, 0.001);
    }

    @Test
    void descontoAcimaDeCinquentaPorCentoDeveSerLimitado() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double resultado = calculadora.calcularValorFinal(20.00, 5, 60);
        assertEquals(50.00, resultado, 0.001);
    }

    @Test
    void bonusPorVolumeDeveSerLimitadoPeloTetoDeCinquentaPorCento(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double resultado = calculadora.calcularValorFinal(10.00, 10, 48);
        assertEquals(50.00, resultado, 0.001);
    }
}
