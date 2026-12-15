package tema3_ejer10;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class Pruebas {

	static Tema3_ejer10 mp;
	
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		mp=new Tema3_ejer10();
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void test() {
		
	}
	@ParameterizedTest
	@CsvSource({
	 "4, 0, 1, false",
	 "3, 1, 3, false",
	 "8, 5 ,5,  true",
	 "2, 1, 9, false"
	 
	 })
	void testMedias(double nota1, double nota2, double nota3, boolean esperado) {
	 boolean res = mp.calcularMedia(nota1, nota2, nota3);
	 assertEquals(esperado, res);
	}
}
