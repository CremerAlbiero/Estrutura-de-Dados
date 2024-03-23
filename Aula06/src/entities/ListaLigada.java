package entities;

public class ListaLigada {
	private No primeiroNo;
	private No ultimoNo;
	private int tamanhoLista;
	
	public ListaLigada(No no, int tamanhoLista, No ultimoNo) {
		this. primeiroNo = null;
		tamanhoLista = 0;
		this.ultimoNo = null;
	}
	
	public ListaLigada() {
		
	}
	
	//método de remover, adicionar em qualquer posição da lista, getTamanhoLista, 
	// String concatenarElementos;
	
	public void addNo(Object elemento) {
		//Adiciona um nó na última posição.
		No aux = new No(elemento, null);
		
		if (primeiroNo == null && ultimoNo == null) {//caso n tenha sido adicionado nenhum nó	
			primeiroNo = ultimoNo = aux;
		}
		
		//para os demais nós
		else {
			ultimoNo.setProximoNo(aux);
		}
		
		tamanhoLista++;
	}
	
	public Object get(int indice) {
		//Recebe o indice iniciando em zero
		//  e retorna o campoi info do no
		// correspondente
		//começa do primeiroNo para conseguir o Ultimo.
		
		Object obj = percorreLista(indice).getInfo();
		return obj; //retorna o objeto com base no indice
	}
	
	public No percorreLista(int indice) {
		No aux = primeiroNo;
		
		for (int i=0; i < indice ; i++) {
			aux.getProximoNo();
		}
		return aux;
	}
	
	public No getNo() {
		return  primeiroNo;
	}
	
	public void setNo(No no) {
		this.primeiroNo = no;
	}
	public int getTamanhoLista() {
		return tamanhoLista;
	}
	public void settamanhoLista(int tamanhoLista) {
		this.tamanhoLista = tamanhoLista;
	}
	public No getUltimoNo() {
		return ultimoNo;
	}
	public void setUltimoNo(No ultimoNo) {
		this.ultimoNo = ultimoNo;
	}

}
