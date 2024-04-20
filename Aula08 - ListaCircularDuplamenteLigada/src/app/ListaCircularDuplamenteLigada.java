package app;


public class ListaCircularDuplamenteLigada {
    private int qtdNos ;
    private NoDuplo primeiroNo;
    
    
    public ListaCircularDuplamenteLigada(){
        qtdNos=0;
        primeiroNo=null;        
    }
    
    public void adicionar(Object item){
        NoDuplo novoNo;
      
        if(primeiroNo==null){
            novoNo=new NoDuplo(null, null, item);
            novoNo.setProximo(novoNo);
            novoNo.setAnterior(novoNo);
            primeiroNo=novoNo;
            qtdNos++;
        }
        else {
            novoNo=new NoDuplo(primeiroNo, primeiroNo.getAnterior(), item);
            primeiroNo.getAnterior().setProximo(novoNo);
            primeiroNo.setAnterior(novoNo);
            qtdNos++;
        }
    }
     public void adicionar(Object item, int indice){
        //adiciona o item na posição referenciada pelo indice começando por zero
        NoDuplo aux;
        NoDuplo novoNo;
        
        aux=percorreLista(indice);
        novoNo = new NoDuplo(aux, aux.getAnterior(), item);
        aux.getAnterior().setProximo(novoNo);
        aux.setAnterior(novoNo);       
        qtdNos++;
        
        
        if ((indice%qtdNos)==0)
            primeiroNo=novoNo;
    }
     
     public void remover(int indice){
        NoDuplo aux;
        if ((indice%qtdNos) == 0) {
           
            aux=primeiroNo.getAnterior();
            primeiroNo=primeiroNo.getProximo();
            primeiroNo.setAnterior(aux);
            qtdNos--;
        }
        else {
        	//remove de qualquer outra posição da lista
            aux=percorreLista(indice-1);
            aux.setProximo(aux.getProximo().getProximo());
            
            //altera o nó anterior
            aux.getProximo().setAnterior(aux);
            qtdNos--;
        }     
    }
     
    public Object getLista(int indice){
        return percorreLista(indice).getInfo();
    }
    
    private NoDuplo percorreLista(int indice){
        NoDuplo aux=primeiroNo;
        
        if(indice > 0) {
            for(int i=0; i<indice;i++){
               aux =  aux.getProximo();
            }
        }
        else if (indice<0) {
            for(int i=indice; i<0;i--){
               aux =  aux.getAnterior();
            }
        }
        return aux;
    }
    
   public int tamanho(){
        return qtdNos;
    }
     
    
   public String imprimirLista(){
       return imprimirLista("Inicio>>", primeiroNo, 0);
   }
   
    public String imprimirLista(String resposta, NoDuplo auxiliar, int contador) {
        
        resposta += " " + auxiliar.getInfo().toString();
        if (contador < qtdNos-1)
            return imprimirLista(resposta, auxiliar.getProximo(),contador+1);
        else
            return resposta +" <<Fim";
        
    }
    
    
    
}
