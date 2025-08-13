package br.edu.infnet.leticiaTP1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import br.edu.infnet.leticia.model.domain.ScientificCalculator;

public class ScientificCalculatorTest {
	
	private ScientificCalculator calculadora;
	
	@BeforeEach 
	void iniciarCalculadoraCientifica() {
		
		 calculadora = new ScientificCalculator();
	}
	
	// ---------- Operações Básicas ----------
	
	@Test
	void deveSomar_QuandoNumero_EntaoRetornarResultadoSoma() {
		
		/* Setup */
		double n1 = 5;
		double n2 = 2;
		double somaEsperada = 7;
		String msg;
		
		/* Execution */
		double adicao = calculadora.add(n1, n2);
		
		/* Assertion */
		msg = String.format("O resultado de %f + %f está incorreto. Deveria ser %f", n1, n2, somaEsperada); 
		assertEquals(somaEsperada, adicao, msg);
	}
	
	@Test
	void deveSubtrair_QuandoNumero_EntaoRetornarSubtracaoCorreta() {
		
		/* Setup */
		double n1 = 5;
		double n2 = 4;
		double subtracaoEsperada = 1;
		String msg;
		
		/* Execution */
		double subtracao = calculadora.subtract(n1, n2);
		
		/* Assertion */
		msg = String.format("O resultado de %f - %f está incorreto. Deveria ser %f", n1, n2, subtracaoEsperada); 
		assertEquals(subtracaoEsperada, subtracao, msg);
	}
	
	
	// ---------- Testes de Exceção ----------
	
	@Test
	void deveLancarException_QuandoRaizNegativa_EntaoRetornarIllegalArgumentException () {
		
		/* Setup */
		double raiz = -10;
		String msgExceptionEsperada = "Negative number";
		String msgExceptionLancada = String.format("Para o cálculo da raiz com número negativo deveria lançar mensagem: %s", msgExceptionEsperada);
		String msg = "A mensagem da exceção IllegalArgumentException está incorreta.";
		
		/* Execution */
		IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> calculadora.squareRoot(raiz), msgExceptionLancada);
		
		/* Assertion */
		assertEquals(msgExceptionEsperada, excecao.getMessage(), msg);
	}
	
	@Test
	void deveLancarException_QuandoNumeroDivididoPorZero_EntaoRetornarIllegalArgumentException() {
		
		/* Setup */
		double num1 = 10;
		double num2 = 0;
		String excecaoEsperada = "Division by zero";
		
		/* Execution */
		IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> calculadora.divide(num1, num2),
				"Deveria lançar IllegalArgumentException para a divisão por 0.");
		
		/* Assertion */
		assertEquals(excecaoEsperada, excecao.getMessage(), "A exception está incorreta.");
	}
	
	// ---------- Métodos Avançados ----------
	
	@Test
	void deveCalcularRaizQuadrada_QuandoNumeroPositivo_EntaoRetornarResultado() {
		
		/* Setup */
		double num = 9;
		double raizQuadradaEsperada = 3;
		String msg;
		
		/* Execution */
		double raizQuadrada = calculadora.squareRoot(num);
		
		/* Assertion */
		msg = String.format("O resultado da raiz quadrada de %f está incorreto. Deveria ser %f", num, raizQuadradaEsperada); 
		assertEquals(raizQuadradaEsperada, raizQuadrada, msg);
	}
	
	@Test
	void deveCalcularLog_QuandoNumeroPositivo_EntaoRetornarValorCorreto() {
		
		/* Setup */
		double num = 10;
		double logaritimoEsperado = 2.30;
		String msg = "O logaritimo está incorreto.";
		
		/* Execution */
		double logaritimo = calculadora.log(num);
		
		/* Assertion */
		assertEquals(logaritimoEsperado, logaritimo, 0.01, msg);
	}
	
	// ---------- Métodos Trigonométricos ----------
	
	@ParameterizedTest(name = "O seno de {0} deve ser {1}.")
	@CsvSource({
		"0.0,0.0",
		"30.0,0.5",
		"45.0,0.7071",
		"90.0,1.0",
		"180.0,0.0"
	})
	@DisplayName("Deve calcular o valor correto do seno para alguns ângulos.")
	void deveCalcularSeno_QuandoAngulo_EntaoRetornarValorCorrreto(double grau, double senoEsperado) {
		
		/* Setup */		
		String msg; 
		
		/* Execution */
		double seno = calculadora.sin(grau);
		
		/* Assertion */
		msg = String.format("O seno de .2f deveria ser .2f, mas foi .2f ", grau, senoEsperado, seno); 
		assertEquals(senoEsperado, seno, 0.01, msg);
	}
	
}
