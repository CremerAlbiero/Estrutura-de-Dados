
public class VetoresMatrizes {
	 public static void main(String[] args){
         /*Exercicio 1 */
        int[] entrada=new int[]{0,1,2,3,4,5,6,7};
        int[] saida;
        VetoresMatrizes vM1=new VetoresMatrizes();
        saida=vM1.inverterVetor(entrada);
        String retorno="";
        String entradaConcatenada="";
        for (int i=0; i<8;i++){
            entradaConcatenada +=entrada[i];
            retorno+=saida[i];
        }
        System.out.println("Vetor Entrada: "+entradaConcatenada);
        System.out.println("Vetor invertido: "+retorno);
        
    }
    public int[] inverterVetor(int[] vetorEntrada){
        /*Crie um método que inverta o vetor de entrada
        e retorne o vetor invertido.
        */
        int[] vetorSaida=new int [8];
        for (int i=0;i<8;i++){
           vetorSaida[7-i]=vetorEntrada[i];

        }
        return vetorSaida;
    }
    
    public int[] concatenaVetorMatriz(int[] vetor1, int[] vetor2, int[] vetor3) {
        /*Exercicio 2 */
        int[][] matrizSaida=new int[8][3];
        
        for(int i=0;i<8;i++) {
            matrizSaida[i][0]=vetor1[i];
            matrizSaida[i][0]=vetor2[i];
            matrizSaida[i][0]=vetor3[i];
        }
        return null;
    }
}
