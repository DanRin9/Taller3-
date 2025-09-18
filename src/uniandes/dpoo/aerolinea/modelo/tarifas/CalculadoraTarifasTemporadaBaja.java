package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Ruta;
import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.cliente.ClienteCorporativo;

public class CalculadoraTarifasTemporadaBaja extends CalculadoraTarifas {

	protected final int COSTO_POR_KM_NATURAL = 600;
	protected final int COSTO_POR_KM_CORPORATIVO = 900;
	protected final double DESCUENTO_PEQ = 0.02;
	protected final double DESCUENTO_MEDIANAS = 0.1;
	protected final double DESCUENTO_GRANDES = 0.2;
	
	
	public CalculadoraTarifasTemporadaBaja() {
		
	}
	
	@Override
	protected int calcularCostoBase(Vuelo vuelo, Cliente cliente) {
		// TODO Auto-generated method stub
		if (cliente.getTipoCliente().equals("Natural")) {
			return COSTO_POR_KM_NATURAL * calcularDistanciaVuelo(vuelo.getRuta());
		}else {
			return COSTO_POR_KM_CORPORATIVO * calcularDistanciaVuelo(vuelo.getRuta());
		}
		
	}

	@Override
	protected double calcularPorcentajeDescuento(Cliente cliente) {
		// TODO Auto-generated method stub
		if (cliente.getTipoCliente().equals("Corporativo")) {
			ClienteCorporativo clienteCorp = (ClienteCorporativo) (cliente);
			if (clienteCorp.getTamanoEmpresa() == 1) {
				return DESCUENTO_PEQ;
				
			}else if (clienteCorp.getTamanoEmpresa() == 2) {
				return DESCUENTO_MEDIANAS;
			}else {
				return DESCUENTO_GRANDES;
			}
		}
		return 0.0;
		
	}

	

}
