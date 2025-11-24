package edu.daw.tema3.Ejercicio1_Entornos;

public class Ejercicio1 {

	public static void main(String[] args) {
		hola();

		for (int i = 1; i <= 10; i++) {
			System.out.println(i);
		}

		int i = 1;
		while (i <= 100) {
			System.out.println(i);
			i++;
		}

	}

	private static void hola() {
		System.out.println("hola");

	}
}