package com.negocio.peluqueriacanina.logica;

import com.negocio.peluqueriacanina.persistencia.PersistenceController;

//la logica recibe..luego crea los objetos y les asigna los valores
public class Controller {
	PersistenceController persistenceContl = new PersistenceController();
	//metodo generico,los valores se los doy en la igu CargarDatos
	public void guardar(String namePet, String race, String color, String observations, String ownerName, String phone,
			String allergy, String specialAttention) {

		// creamos duenio y asignamos valores
		Duenio duenio = new Duenio();
		duenio.setName(ownerName);//recibo de la igu
		duenio.setPhone(phone);

		Mascota mascota = new Mascota();
		mascota.setName(ownerName);
		mascota.setRace(race);
		mascota.setColor(color);
		mascota.setAllergies(allergy);
		mascota.setSpecialAttenction(specialAttention);
		mascota.setObservations(observations);
		mascota.setOwner(duenio);

		persistenceContl.guardar(duenio, mascota);
	}
}
