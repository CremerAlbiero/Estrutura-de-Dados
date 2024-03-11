
public class PilhaVetor {
	
	int registraTopo;
    String[] vetorPilha; //estrutura de dados que armazena.

    public PilhaVetor(int tamanho) {
        registraTopo = 0;
        vetorPilha = new String[tamanho];
    }
    
    // usar if (){} quando houver duas ou mais instruções.
    
    public void empilhar(String entrada) {
    	if (!isFull()) {
	    	vetorPilha[registraTopo] = entrada;
	    	registraTopo++;
    	}
    }
    
    public String desempilhar() {
    	if(!isEmpty()) {
	    	registraTopo--;
	    	return vetorPilha[registraTopo]; 
    	}
    	else {
    		return "Não há como desempilhar vetor está vazio";
    	}
	    	
    }
    
	// Método isFull() verifica se a pilha está cheia e retorna True. 
	// Se está vazia, retorna False.
    public boolean isFull() {
    	if(vetorPilha.length==registraTopo)
    		return true;
    	else
    		return false;
    }
    
    public boolean isEmpty() {
    	if(vetorPilha.length==0)
    		return true;
    	else
    		return false;
    }
}
