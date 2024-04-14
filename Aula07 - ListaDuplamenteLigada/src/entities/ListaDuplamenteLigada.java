package entities;


public class ListaDuplamenteLigada {
	private NoDuplo primeiroNo;
	private NoDuplo anteriorNo;
	private NoDuplo ultimoNo;
	private int tamanhoLista;
	
	public ListaDuplamenteLigada(NoDuplo noDuplo, NoDuplo anteriorNo, NoDuplo ultimoNo) {
		this. primeiroNo = null;
		this.anteriorNo = null;
		this.ultimoNo = null;
		tamanhoLista = 0;
	}
	
	public ListaDuplamenteLigada() {
		
	}
	
	public void addNo(Object elemento) {
		NoDuplo novoNo = new NoDuplo(elemento, null, null);
		
		if (primeiroNo == null && ultimoNo == null) {	
			anteriorNo = null;
			primeiroNo = ultimoNo = novoNo;
		}
		
		else {                                                                                                         
			ultimoNo.setProximo(novoNo);
			novoNo.setAnterior(ultimoNo);
			novoNo.setProximo(null);
		}
		ultimoNo = novoNo;
		tamanhoLista++;
	}
	
	public void addNo(Object elemento, int indice) {
	    if (indice < 0 || indice > tamanhoLista) {
	        throw new IndexOutOfBoundsException("Posição inválida.");
	    }

	    NoDuplo novoNo = new NoDuplo(elemento, null, null);
	    if (indice == 0) {
	        novoNo.setProximo(primeiroNo);
	        primeiroNo = novoNo;
	        if (ultimoNo == null) {
	            ultimoNo = novoNo;
	        }
	        tamanhoLista++;
	        return;
	    }
	    
	    //último nó
	    if (indice == tamanhoLista-1) {
	    	ultimoNo.setProximo(novoNo);
	    	novoNo.setAnterior(ultimoNo);
	    	
	    	ultimoNo = novoNo;
	    	novoNo.setProximo(null);
	    	tamanhoLista++;
	    	return;
	    }
	    
	 

	    NoDuplo anterior = percorreLista(indice-1);
	    NoDuplo prox = anterior.getProximo();
	    
	    novoNo.setProximo(prox);
	    novoNo.setAnterior(anterior);
	    anterior.setProximo(novoNo);
	    prox.setAnterior(novoNo);
	    
	    tamanhoLista++;
	}
	
	public void removeNo(int indice) {
		if (indice < 0 || indice >= tamanhoLista) {
	        throw new IndexOutOfBoundsException("Índice fora dos limites da lista.");
	    }

		if (indice == 0) {
	        primeiroNo = ultimoNo = null;
	        tamanhoLista--;
	        return;
	    }
		
		//se for o último nó
		if (indice == tamanhoLista-1) {
	        ultimoNo = anteriorNo;
	       // if this line is removed it'll work ultimoNo.setProximo(null);
	        tamanhoLista--;
	        return;
	    }
		
		NoDuplo atual = percorreLista(indice);
	    NoDuplo anterior = atual.getAnterior();
	    NoDuplo proximo = atual.getProximo();
	   
	    anterior.setProximo(proximo);
		proximo.setAnterior(anterior);

	    tamanhoLista--;
	}
	
	
	public Object get(int indice) {
		//começa do primeiroNo para conseguir o último e retorna o objeto com base no indice.
		Object obj = percorreLista(indice).getInfo();
		return obj;
	}
	
	public NoDuplo percorreLista(int indice) {
		NoDuplo aux = primeiroNo;
		
		for (int i=0; i < indice ; i++) {
			aux = aux.getProximo();
		}
		return aux;
	}
	
	public Object getPrimeiroNo() {
		return  primeiroNo.getInfo();
	}
	
	public Object getUltimoNo() {
		return ultimoNo.getInfo();
	}
		
	public int getTamanhoLista() {
		return tamanhoLista;
	}
		
	public void setUltimo(NoDuplo ultimoNo) {
		this.ultimoNo = ultimoNo;
	}
	
}


