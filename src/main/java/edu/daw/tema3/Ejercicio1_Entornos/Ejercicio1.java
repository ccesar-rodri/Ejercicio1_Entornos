package edu.daw.tema3.Ejercicio1_Entornos;

public class Ejercicio1 {

	public static void main(String[] args) {

		int i = 1;
		while (i <= 100) {
			System.out.println(i++);
		}


		hola1();
		hola2();
	}

	private static void hola1() {

		System.out.println("hola1");
	}

	private static void hola2() {

		System.out.println("hola2");

	}

	private static void hola3() {
		System.out.println("hola3");
	}
	
	private static void hola4() {
		System.out.println("hola4");

	}
}