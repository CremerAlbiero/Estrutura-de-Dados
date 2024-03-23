package entities;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NoTest {


	@Test
	public void testCriacaoLista() {
		
		ListaLigada minhaLista=new ListaLigada();
		minhaLista.addNo("Rodrigo");
		minhaLista.get(0);
		
		System.out.println(minhaLista.get(0));
	}

	


}