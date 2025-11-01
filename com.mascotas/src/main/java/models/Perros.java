package models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name ="perros")
public class Perros {

	@Id
	@Column (name = "id_perro")
	private int id_perro;
	
	@Column (name = "nombre")
	private String nombre;
	
	@Column (name = "raza")
	private String raza;
	
	@Column (name = "color")
	private String color;

	public Perros() {
		
	}
	
	public Perros(String nombre, String raza, String color) {
		this.nombre = nombre;
		this.raza = raza;
		this.color = color;
	}

	public int getId_perro() {
		return id_perro;
	}

	public void setId_perro(int id_perro) {
		this.id_perro = id_perro;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getRaza() {
		return raza;
	}

	public void setRaza(String raza) {
		this.raza = raza;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	@Override
	public String toString() {
		return "Perros [id_perro=" + id_perro + ", nombre=" + nombre + ", raza=" + raza + ", color=" + color + "]";
	}
	
	
	
}
