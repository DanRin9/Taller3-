package uniandes.dpoo.aerolinea.modelo;

import org.json.JSONObject;

public class Avion {
	private String nombre;
	private int capacidad;
	
	public Avion(String nombre, int capacidad) {
		
		this.nombre = nombre;
		this.capacidad = capacidad;
	}
	
	public String getNombre() {
		return this.nombre;
	}
	
	public int getCapacidad() {
		return this.capacidad;
	}
	
	public JSONObject toJSON() {
		JSONObject jAvion = new JSONObject();
		jAvion.put("nombre", this.nombre);
		jAvion.put("capacidad", this.capacidad);
		
		return jAvion;
	}
	
	public static Avion fromJSON(JSONObject jAvion) {
		String nombre = jAvion.getString("nombre");
		int capacidad = jAvion.getInt("capacidad");
		
		return new Avion(nombre, capacidad);
		
	}
	
	
	
	

}
