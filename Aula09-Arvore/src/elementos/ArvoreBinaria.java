package elementos;

public class ArvoreBinaria {
	private NoBinario raiz;

	public ArvoreBinaria(Object info) {
		raiz = new NoBinario(info, null, null);
	}

	public void addNoOrdenado(int valor, NoBinario no) {
		// Se valor for menor que o valor do nó, adicionamos à esquerda, se não à direita.
		
		if (valor < (int)no.getInfo()) {
			if (no.getEsquerda() == null) {
				no.setEsquerda(new NoBinario(valor, null, null));
			} 
			else {
				addNoOrdenado(valor, no.getEsquerda());
			}
		}
		else {
			if (no.getDireita() == null) {
				no.setDireita(new NoBinario(valor, null, null));
			}
			else {
				addNoOrdenado(valor, no.getDireita());
			}		
		}
   }
	
	
	private int buscar(int valor, NoBinario no, int profundidade) {
		//valor = var | no = raiz | pronfundidade = 0
		int resposta = -1;
		
		if((int) no.getInfo() == valor) {
			return profundidade;
		}
		
		else {
			//verifica se o no da esquerda e o da direita não é null
			// se não for null , busca nesses nós
			
			if(valor < (int) no.getInfo() && no.getEsquerda() != null)
				resposta = buscar(valor, no.getEsquerda(), profundidade++);
			
			else if (no.getDireita() != null) {
				resposta = buscar(valor, no.getDireita(), profundidade++);
			}
		}
		
		return resposta;
	}
	
	public void imprimir() {
		imprimir(raiz);
	}
	
	private void imprimir(NoBinario no) {
		System.out.println("No: " + no.getInfo());
		if(no.getEsquerda() != null)
			imprimir(no.getEsquerda());
		
		if (no.getDireita() != null)
			imprimir(no.getDireita());
	}
}
