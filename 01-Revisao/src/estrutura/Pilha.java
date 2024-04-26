package estrutura;

import java.util.NoSuchElementException;

public class Pilha {
	Object array[]; //array de objeto
	private int topo;
	

	public Pilha(int tamanho) {
		this.array = new Object[tamanho];
		this.topo = 0;
	}
	
	public void push(Object obj) {
		if (!isFull()) {
			array[topo] = obj;
			topo++;
		}
		else {
			this.amortizacao();
			topo++;
			array[topo] = obj;
		}
	}
	
	public Object pop() {
		if (!isEmpty()) {
			topo--;
			return array[topo];
		}
		else {
			throw new NoSuchElementException("A pilha está vazia.");
		}
	}
	
	//observa o topo
	public Object topo() {
		if (!isEmpty()) {
			return array[topo-1];
		}
		else {
			return null;
		}
		
	}
	
	public int tamanho() {
		return topo;
	}
	
	public void amortizacao() {
		Object newArray[] = new Object[topo*2];
		
		//recebe os objetos da array.
		for (int i=0; i<array.length;i++) {
			newArray[i] = array[i];
		}
		this.array = newArray;
	}
	
	public boolean isFull() {
		return this.topo == array.length;
		
	}
	
	public boolean isEmpty() {
		return topo == 0;
	}
	
	

}
