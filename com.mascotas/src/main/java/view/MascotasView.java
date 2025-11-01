package view;

import controllers.GatoControllers;
import controllers.PerroControllers;

public class MascotasView {

	public static void main(String[] args) {

		
		//String perro = new PerroControllers().createPerro("Anivia", "Pastor Aleman", "Marron y Gris");
		//String gato = new GatoControllers().createGato("Mari", "Persa", "Atrigrado gris");
		//String perro = new PerroControllers().deletePerro(4);
		//String gato = new GatoControllers().deleteGato(4);
		//String perro = new PerroControllers().updatePerro(3, "Nala");
		//String gato = new GatoControllers().updateGato(3, "Lluvia");
		
		String gato = new GatoControllers().getGato(2);
		System.out.println(gato);
		
		String perro = new PerroControllers().getPerro(2);
		System.out.println(perro);
		
	}

}
