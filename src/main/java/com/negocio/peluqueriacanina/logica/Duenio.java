package com.negocio.peluqueriacanina.logica;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Duenio {//la relacion solo esta en mascota
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int idOwner;
	private String name;
	private String phone;

	public Duenio() {
	}// Constructor vacia.Para crear una instancia sin cargar datos, o usar sus metodos

	public Duenio(int idOwner, String name, String phone) {
		this.idOwner = idOwner;
		this.name = name;
		this.phone = phone;
	}

	public int getIdOwner() {
		return idOwner;
	}

	public void setIdOwner(int idOwner) {
		this.idOwner = idOwner;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

}
