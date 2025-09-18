package uniandes.dpoo.aerolinea.modelo;

import java.util.*;

import org.json.JSONObject;

import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.tarifas.CalculadoraTarifas;
import uniandes.dpoo.aerolinea.tiquetes.GeneradorTiquetes;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;


public class Vuelo {
	
	private Avion avion;
	private String fecha;
	private Ruta ruta;
	private Map<String, Tiquete> tiquetes;
	
	public Vuelo(Ruta ruta, String fecha, Avion avion) {
		this.ruta = ruta;
		this.avion = avion;
		this.fecha = fecha;
	}
	
	public Ruta getRuta() {
		return this.ruta;
	}
	
	public String getFecha() {
		return this.fecha;
	}
	
	public Avion getAvion() {
		return this.avion;
	}
	
	public Collection<Tiquete> getTiquietes(){
		return this.tiquetes.values();
	}
	
	public int venderTiquetes(Cliente cliente, CalculadoraTarifas calculadora, int cantidad) {


		int tarifa = calculadora.calcularTarifa(this, cliente);

		int valorTotal = cantidad * tarifa;


		for (int i = 0; i < cantidad; i++) {


		Tiquete nTiquete = GeneradorTiquetes.generarTiquete(this, cliente, tarifa);

		nTiquete.marcarComoUsado();

		this.tiquetes.put(nTiquete.getCodigo(), nTiquete);


		}


		return valorTotal;


		}
	
	public boolean equals(Object obj) {
		return false;
	}
	
	public JSONObject toJSON() {
		JSONObject jVuelo = new JSONObject();
		jVuelo.put("Ruta", getRuta().toJSON());
		jVuelo.put("fecha", this.fecha);
		jVuelo.put("Avion",getAvion().toJSON());
		
		return jVuelo;
	}
	
	public static Vuelo fromJSON (JSONObject jVuelo) {
		
		Ruta ruta = Ruta.fromJSON(jVuelo.getJSONObject("Ruta"));
		String fecha = jVuelo.getString("fecha");
		Avion avion = Avion.fromJSON(jVuelo.getJSONObject("Avion"));
		
		return new Vuelo(ruta, fecha, avion);
		
		
		
	}
	
	

}
