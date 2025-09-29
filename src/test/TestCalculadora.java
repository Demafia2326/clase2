package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pkg.Calculadora;

class TestCalculadora {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		System.out.println("Before ALL");
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		System.out.println("After ALL");
	}

	@BeforeEach
	void setUp() throws Exception {
		System.out.println("Before EACH");
	}

	@AfterEach
	void tearDown() throws Exception {
		System.out.println("After EACH");
	}

	@Test
	void testSuma() {
		int valorEsperado = 3;
		int valorReal = Calculadora.suma(1, 2);
		assertEquals(valorEsperado, valorReal);
	}
	
	@Test
	void testResta() {
		int valorEsperado = -1;
		int valorReal = Calculadora.resta(1, 2);
		assertEquals(valorEsperado, valorReal);
	}
	
	@Test
	void testMultiplicacion() {
		int valorEsperado = 2;
		int valorReal = Calculadora.multiplicacion(1, 2);
		assertEquals(valorEsperado, valorReal);
	}
	
	@Test
	void testDivision() {
		int valorEsperado = 2;
		int valorReal = Calculadora.division(4, 2);
		assertEquals(valorEsperado, valorReal);
	}

}
