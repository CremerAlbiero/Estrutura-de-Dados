package estrutura;

public class ListaLigada {
	private No primeiroNo;
	private No ultimoNo;
	private int qtdNos;
	
	public ListaLigada() {
		this.primeiroNo = null;
		ultimoNo = null;
		this.qtdNos = 0;
	}
	
	//add no final por padrão.
	public void add(No novoNo) {
		if (qtdNos == 0) {
			primeiroNo = novoNo;
		}
		else {
			ultimoNo.setProximo(novoNo);
		}
		ultimoNo = novoNo;
		qtdNos++;
	}
	
	public void add(No novoNo, int index) {
		if (index<0 || index>qtdNos) {
			throw new IndexOutOfBoundsException("Índice inválido.");
		}
		
		if (index==0) {
			if (qtdNos == 0) {
				primeiroNo = ultimoNo = novoNo;
				return;
			}
			else {
				novoNo.setProximo(primeiroNo);
				primeiroNo = novoNo;
				return;
			}			
		}
		
		else if (index == qtdNos) {
			ultimoNo.setProximo(novoNo);
			ultimoNo = novoNo;
		} 
		
		else {
			No aux = percorreLista(index);
			No anterior = percorreLista(index-1);
			anterior.setProximo(novoNo);
			novoNo.setProximo(aux);
		}	
		qtdNos++;
	}
	
	public No percorreLista(int index) {
		No aux = primeiroNo;
		for(int i=0;i<index;i++) {
			aux = aux.getProximo();
		}
		return aux;
	}
	
	public void remove() {
		if (qtdNos==0) {
			throw new IllegalArgumentException("Não há nenhum nó na lista.");
		}
		
		if (qtdNos == 1) {
			primeiroNo = ultimoNo = null;
		}
		
		else {
			No aux = percorreLista(qtdNos-1);
			ultimoNo = aux;
			ultimoNo.setProximo(null);
		}
		qtdNos--;
	}
	
	public void remove(int index) {
		if (qtdNos==0) {
			throw new IllegalArgumentException("Não há nenhum nó na lista.");
		}
		if (index<0 || index>=qtdNos) {
			throw new IndexOutOfBoundsException("Índice inválido");
		}
		        
		if (index == 0) {
	        if (qtdNos == 1) {
				primeiroNo = ultimoNo = null;
			} 
	        else {
				primeiroNo = primeiroNo.getProximo();
			}
			
		}
        else if (index == qtdNos-1) {
        	ultimoNo = percorreLista(index-1);
        	ultimoNo.setProximo(null);
        }
        
        //remover meio da lista. 
		else {
			No aux = percorreLista(index-1); //anterior 
			aux.setProximo(aux.getProximo().getProximo());
		}
		qtdNos--;
	}
	
	
	public No getPrimeiroNo() {
		return primeiroNo;
	}
	
	public void setPrimeiroNo(No primeiroNo) {
		this.primeiroNo = primeiroNo;
	}
	
	public No getUltimoNo() {
		return ultimoNo;
	}
	
	public int tamanho() {
		return qtdNos;
	}	
	
	public ListaLigada getLista() {
		return this;
	}
}
