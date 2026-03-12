package Actividad_2;

public class Main {

	public static void main(String[] args) {
		Automovil auto1 = new Automovil();

		auto1.marca = "BMW";

		auto1.modelo = "23";

		auto1.nombreDueno = "Maye";

		auto1.llenarTanque();

		auto1.encender();

		auto1.avanzar();

		auto1.abrirPuerta();

		auto1.mostrarDatos();

		Automovil auto2 = new Automovil();

		auto1.marca = "BMW";

		auto1.modelo = "22";

		auto1.nombreDueno = "Alli";

		System.out.println(auto1.marca); 

	}

}
