package app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Principal {
	public static void main(String[] args) {
	List<String> valores = new ArrayList<String>();
	
	valores.add("A");
	valores.add("C");
	valores.add("D");
	valores.add("B");
	valores.add("E");
	valores.add("d");
	
	for (String valor : valores) {
		System.out.println(valor);
	}
	System.out.println();
	
	
	Collections.sort(valores); 
		
	
	}
  }
