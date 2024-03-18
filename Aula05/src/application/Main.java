package application;

import java.time.LocalDate;

import entities.Fila;
import entities.Pessoa;

public class Main {

	public static void main(String[] args) {
		//executavel
		
		System.out.println(LocalDate.now());
		Pessoa pedro = new Pessoa("Pedro", "00000000000", "19890318");
		Pessoa maria = new Pessoa("Maria", "00000000000", "19351218");
        Pessoa joao = new Pessoa("João", "11111111111", "19900525");
        Pessoa ana = new Pessoa("Ana", "22222222222", "19871210");
        Pessoa carlos = new Pessoa("Carlos", "33333333333", "19510405");
        Pessoa julia = new Pessoa("Julia", "44444444444", "19820615");
        Pessoa lucas = new Pessoa("Lucas", "55555555555", "19450120");
        Pessoa fernanda = new Pessoa("Fernanda", "66666666666", "19940928");
        Pessoa fatima = new Pessoa("Fátima", "77777777777", "19851103");
        Pessoa camila = new Pessoa("Camila", "88888888888", "19731022");
        Pessoa andre = new Pessoa("André", "99999999999", "19410914");
        Pessoa francisca = new Pessoa("Francisca", "1111111111", "19590318");
		
		Fila fila1 = new Fila();
        fila1.addFila(pedro);
        fila1.addFila(fernanda);
        fila1.addFila(fatima);
        fila1.addFila(camila);
        fila1.addFila(andre);
        fila1.addFila(carlos);
        fila1.addFila(ana);
        fila1.addFila(maria);
        fila1.addFila(joao);
        fila1.addFila(julia);
        fila1.addFila(lucas);
        fila1.addFila(francisca); //tem exatos 65 anos.
		
		System.out.println(fila1.getFila());
		System.out.println("\nAtendimento atual: " + fila1.getOrdem(0));
		System.out.println("\nÚltimo da fila: " + fila1.getOrdem(fila1.getTamanhoFila() - 1));
	}

}


