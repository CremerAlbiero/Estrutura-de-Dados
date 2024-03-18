package entities;

import java.util.ArrayList;
import java.util.List;

public class Fila {
	private List<String> fila;
	
	
	public Fila() {
		this.fila = new ArrayList<>();
	}
	
	
	// checks
	public List<String> addFila (Pessoa pessoa) {
		if (temAtendPreferencial(pessoa)) {
			fila.add(0, pessoa.getName() + " - " + pessoa.getIdade());
		}
		else {
			fila.add(pessoa.getName() + " - " + pessoa.getIdade());
		}
		return fila;
	}
	
	public boolean temAtendPreferencial(Pessoa pessoa) {
		return pessoa.getIdade() >= 65;
	}
	

    //getters
	public List<String> getFila() {
		return fila;
	}
	
	public String getOrdem(int i) {
		return fila.get(i);
	}
	
	public int getTamanhoFila() {
		return fila.size();
	}
	
	
}
