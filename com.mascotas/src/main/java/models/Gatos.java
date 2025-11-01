package models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name ="gatos")
public class Gatos {

	@Id
	@Column (name = "id_gato")
	private int id_gato;
	
	@Column (name = "nombre")
	private String nombre;
	
	@Column (name = "raza")
	private String raza;
	
	@Column (name = "color")
	private String color;
	
	public Gatos() {
		
	}
	
	public Gatos(String nombre, String raza, String color) {
		this.nombre = nombre;
		this.raza = raza;
		this.color = color;
	}
	public int getId_gato() {
		return id_gato;
	}
	public void setId_gato(int id_gato) {
		this.id_gato = id_gato;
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
		return "Gatos [id_gato=" + id_gato + ", nombre=" + nombre + ", raza=" + raza + ", color=" + color + "]";
	}
	
	
	
}
