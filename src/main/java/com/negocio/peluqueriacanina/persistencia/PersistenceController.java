package com.negocio.peluqueriacanina.persistencia;

import com.negocio.peluqueriacanina.logica.Duenio;
import com.negocio.peluqueriacanina.logica.Mascota;

public class PersistenceController {
	DuenioJpaController duenioJpa = new DuenioJpaController();
	MascotaJpaController mascotaJpa = new MascotaJpaController();
	
	
	
	public void guardar(Duenio duenio, Mascota mascota) {
		duenioJpa.create(duenio);
		mascotaJpa.create(mascota);
	}
}
