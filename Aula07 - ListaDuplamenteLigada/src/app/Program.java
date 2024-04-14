package app;

import entities.ListaDuplamenteLigada;

public class Program {

	public static void main(String[] args) {

		ListaDuplamenteLigada lista = new ListaDuplamenteLigada();
		System.out.println("Adicionando Elementos na lista.");
		lista.addNo("A");
		lista.addNo("C");
		lista.addNo("F");
		lista.addNo("D");
		printList(lista);

		System.out.println("\nRemovendo elemento da lista Index 2:");
		lista.removeNo(2);
		printList(lista);

		System.out.println("\nAdicionando elemento no Index 1:");
		lista.addNo("B", 1); 
		printList(lista);
		
		System.out.println("\nAdicionando elemento no Index 0:");
		lista.addNo("Z", 0); 
		printList(lista);
		
		System.out.println("\nAdicionando elemento no último Index:");
		lista.addNo("E", 4); 
		printList(lista);
		
		System.out.println("\nRemovendo no último Index:");
		lista.removeNo(5); 
		printList(lista);
		
	}

	private static void printList(ListaDuplamenteLigada lista) {
		System.out.print("List: ");
		for (int i = 0; i < lista.getTamanhoLista(); i++) {
			System.out.print(lista.get(i) + " ");
		}
		System.out.println();
	}

}