package com.negocio.peluqueriacanina.logica;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Mascota {//mapeo la clase mascota como identidad(tabla)
	
	@Id//PK
	@GeneratedValue(strategy =  GenerationType.SEQUENCE)//genera el num cliente automaticamente.secuencialmente
	private int idPet;
	private String name;
	private String race;
	private String color;
	private String allergies;
	private String specialAttenction;
	private String observations;

	@OneToOne//relacion 1 a 1 dueño a mascota
	private Duenio owner;//la mascota tiene un dueño
	
	
	
	public Mascota() {
	}

	public Mascota(int idPet, String name, String race, String color, String allergies, String specialAttenction,
			String observations, Duenio owner) {
		this.idPet = idPet;
		this.name = name;
		this.race = race;
		this.color = color;
		this.allergies = allergies;
		this.specialAttenction = specialAttenction;
		this.observations = observations;
		this.owner = owner;
	}

	public int getIdPet() {
		return idPet;
	}

	public Duenio getOwner() {
		return owner;
	}

	public void setOwner(Duenio owner) {
		this.owner = owner;
	}

	public void setIdPet(int idPet) {
		this.idPet = idPet;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRace() {
		return race;
	}

	public void setRace(String race) {
		this.race = race;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getAllergies() {
		return allergies;
	}

	public void setAllergies(String allergies) {
		this.allergies = allergies;
	}

	public String getSpecialAttenction() {
		return specialAttenction;
	}

	public void setSpecialAttenction(String specialAttenction) {
		this.specialAttenction = specialAttenction;
	}

	public String getObservations() {
		return observations;
	}

	public void setObservations(String observations) {
		this.observations = observations;
	}

}
