package entities;

import java.time.LocalDate;

public class Pessoa {
	private String name;
	private String cpf;
	private String dataNasc;
	private String ID;
	private static int proxCodigo = 1;
	
	//constructor
	public Pessoa(String name, String cpf, String dataNasc) {
		this.name = name;
		this.cpf = cpf;
		this.dataNasc = dataNasc;
		this.ID = proxCodigo + "-" + getNamePrefix();
		proxCodigo++;
	}

	
	//getters e setters
	public String getID() {
		return this.ID;
		
	}
	
	public String getName() {
		return this.name;
	}
	
	public String getCpf() {
		return this.cpf;
	}
	
	public String getNamePrefix() {
		return this.name.substring(0, 3).toUpperCase();	
	}
	
	//AAAAMMDD
	public int getIdade() {
		int ano = Integer.parseInt(this.dataNasc.substring(0, 4));
		int mes = Integer.parseInt(this.dataNasc.substring(4, 6));
		int dia = Integer.parseInt(this.dataNasc.substring(6, 8));
		
        LocalDate hoje = LocalDate.now();
        int idade = hoje.getYear() - ano;
        
        if (hoje.getMonthValue() < mes || (hoje.getMonthValue() == mes && hoje.getDayOfMonth() < dia)) {
        	idade --;
        }		
		return idade;
	}
	

}



