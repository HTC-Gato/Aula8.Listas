package app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import modelo.Pessoa;

public class Principal {
	public static void main(String[] args) {
		

	List<Pessoa> lista = new ArrayList<Pessoa>();
	
	lista.add(new Pessoa("555", "Amanda", 40));
	lista.add(new Pessoa("333", "Jeferson", 41));
	lista.add(new Pessoa("222", "Jacinto", 39));
	lista.add(new Pessoa("444", "Gabriela", 42));
	
	
	for (Pessoa pessoa : lista) {
		System.out.println(pessoa);
	}
	System.out.println();
	
	
	Collections.sort(lista); 
	for (Pessoa pesssoa : lista);
	     System.out.println("pessoa");
		
	
	}
  }
