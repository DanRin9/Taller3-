package uniandes.dpoo.aerolinea.modelo.cliente;

import java.util.ArrayList;
import java.util.List;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;

public class ClienteNatural extends Cliente{
	
	private String nombre;
	public final String NATURAL = "Natural";
	
	public ClienteNatural(List<Tiquete> tiquetesSinUsar, List<Tiquete> tiquetesUsados, String nombre) {
		super(tiquetesSinUsar, tiquetesUsados);
		this.nombre = nombre;
		
	}
	
	public ClienteNatural(String nombre) {
		super(new ArrayList<Tiquete>(), new ArrayList<Tiquete>());
		this.nombre = nombre;
		
	}

	

	
	@Override
	public String getTipoCliente() {
		
		return this.NATURAL;
	}

	@Override
	public String getIdentificador() {
		
		return "NAT-" + nombre.toUpperCase();
	}


	
}
