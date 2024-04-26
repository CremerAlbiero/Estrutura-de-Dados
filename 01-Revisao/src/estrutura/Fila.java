package estrutura;

public class Fila {
	private Object array[];
	private int tamanho;

	public Fila() {
		this.array = new Object[10]; //iniciando com 10 elementos
		this.tamanho = 0;
	}
	
	public Fila(int capacidade) {
		this.array = new Object[capacidade];
		this.tamanho = 0;
	}
	
	public void enqueue(Object obj) {
		if (!isFull()) {
			array[tamanho] = obj;
			tamanho++;
		}
		else {
			this.expand();
			array[tamanho] = obj;
			tamanho++;
		}
	}
	
	public Object dequeue() {
		if (!isEmpty()) {
			Object primeiroElemento = array[0];
			for (int i=0; i<tamanho-1; i++) {
				array[i] = array[i+1];
			} array[tamanho-1] = null;
			tamanho--;
			
			return primeiroElemento;
		}
		
		else {
			throw new IllegalArgumentException("Fila está vazia");
		}
	}
	
	//retorna primeiro elemento.
	public Object peek() {
		if (!isEmpty()) {
			return array[0];
		}
		return null;
	}
	
	public void expand() {
		Object newArray[] = new Object[tamanho*2];
		
		for (int i=0;i<array.length;i++) {
			newArray[i] = array[i];
		}
		this.array = newArray;
	}
	
	public int tamanhoFila() {
		return tamanho;
	}
	
	public boolean isFull() {
		return array.length == tamanho;
	}
	
	public boolean isEmpty() {
		return tamanho == 0;
	}
	
}
