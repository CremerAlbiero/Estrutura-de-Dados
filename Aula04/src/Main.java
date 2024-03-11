
public class Main {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PilhaVetor pilhaA = new PilhaVetor(8);
		
		pilhaA.empilhar("A");
		pilhaA.empilhar("B");
		pilhaA.empilhar("C");
		pilhaA.empilhar("D");
		pilhaA.empilhar("E");
		pilhaA.empilhar("F");
		pilhaA.empilhar("G");
		pilhaA.empilhar("H");
		
		System.out.println("Desempilhar: " + pilhaA.desempilhar());
		System.out.println("Desempilhar: " + pilhaA.desempilhar());
		System.out.println("Desempilhar: " + pilhaA.desempilhar());
		System.out.println("Desempilhar: " + pilhaA.desempilhar());
		System.out.println("Desempilhar: " + pilhaA.desempilhar());
		System.out.println("Desempilhar: " + pilhaA.desempilhar());
		System.out.println("Desempilhar: " + pilhaA.desempilhar());
		System.out.println("Desempilhar: " + pilhaA.desempilhar());
		
		System.out.println(pilhaA.isFull());
	}

}
