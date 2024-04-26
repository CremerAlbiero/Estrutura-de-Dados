package app;

import estrutura.ListaLigada;
import estrutura.No;

public class Program {

	public static void main(String[] args) {
		ListaLigada lista = new ListaLigada();
		No no1 = new No("A");
		No no2 = new No("B"); 
		No no3 = new No("C"); 
		No no4 = new No("D");
		No no5 = new No("E");
		No no6 = new No("F");
		No no7 = new No("G");
		
		
		lista.add(no1);
		lista.add(no2);
		lista.add(no3);
		lista.add(no4); //D
		lista.add(no5, 0);
		
		lista.add(no6, 4);	
		lista.add(no7, 1);
		
		
		for (int i=0; i<lista.tamanho()+1;i++) {
			System.out.println(lista.percorreLista(i).getInfo());
		}
	

		
	}

}
