package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Aeropuerto;
import uniandes.dpoo.aerolinea.modelo.Ruta;
import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import java.util.*;

public abstract class CalculadoraTarifas {
	
	public double IMPUESTO = 0.28;
	
	public CalculadoraTarifas() {
		
	}
	
	public int calcularTarifa(Vuelo vuelo, Cliente cliente) {

		int costoBase = calcularCostoBase(vuelo, cliente);
		
		double descuento = calcularPorcentajeDescuento(cliente);
		
		costoBase = (int) (costoBase - (costoBase * descuento));
		
		int impuesto = calcularValorImpuesto(costoBase);
		
		
		int tarifa = costoBase + impuesto;
		
		// 'un descuento que podría aplicarse sobre el costo base, y un impuesto que se aplica sobre el costo base menos el descuento" segun la documentacion
		
		
		
		return tarifa;
	}
	
	protected abstract int calcularCostoBase(Vuelo vuelo, Cliente cliente);
		
	protected abstract double calcularPorcentajeDescuento(Cliente cliente);
	
	protected int calcularDistanciaVuelo(Ruta ruta) {
		
		Aeropuerto origen = ruta.getOrigen();
		Aeropuerto destino = ruta.getDestino();
		
		int distancia = origen.calcularDistancia(origen, destino);
		
		
		return distancia;
	}
	
	protected int calcularValorImpuesto(int costoBase) {
		
		return (int) (costoBase*IMPUESTO);
	}
	
	
	
	
	
		
	
	

}
