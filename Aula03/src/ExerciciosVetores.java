
public class ExerciciosVetores {
	
	public int converterBinarioDecimal(int[] entrada) {
		int[] decimal=new int[] {128, 64, 32, 16, 8, 4, 2, 1};
		double[] decimalAndreza = new double[8];
		int soma=0;
		int index=7;
		
		for(int pot=0;pot<8;pot++) {
			decimalAndreza[index] = Math.pow(2, pot);
			System.out.print(decimalAndreza[pot] + "\t");
			soma = soma + (decimal[pot] * entrada[pot]);
			index--;
		}
		System.out.println("\n ====== Entrada =======");
		
		for(int i = 0; i < 8; i++) {
			System.out.println(entrada[i] + "\t");
		}
		System.out.println("\n Resposta: " + soma);
		return soma;
	}
}
