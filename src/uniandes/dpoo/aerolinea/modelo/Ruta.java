package uniandes.dpoo.aerolinea.modelo;

/**
 * Esta clase tiene la información de una ruta entre dos aeropuertos que cubre una aerolínea.
 */
import java.util.*;

import org.json.JSONObject;

public class Ruta
{
    // TODO completar
	private Aeropuerto destino;
	private Aeropuerto origen;
	private String horaSalida;
	private String horaLlegada;
	private String codigoRuta;
	
	


    public Ruta(Aeropuerto origen, Aeropuerto destino, String horaSalida, String horaLlegada, String codigoRuta) {
		
		this.destino = destino;
		this.origen = origen;
		this.horaSalida = horaSalida;
		this.horaLlegada = horaLlegada;
		this.codigoRuta = codigoRuta;
	}

	/**
     * Dada una cadena con una hora y minutos, retorna los minutos.
     * 
     * Por ejemplo, para la cadena '715' retorna 15.
     * @param horaCompleta Una cadena con una hora, donde los minutos siempre ocupan los dos últimos caracteres
     * @return Una cantidad de minutos entre 0 y 59
     */
    public static int getMinutos( String horaCompleta )
    {
        int minutos = Integer.parseInt( horaCompleta ) % 100;
        return minutos;
    }

    /**
     * Dada una cadena con una hora y minutos, retorna las horas.
     * 
     * Por ejemplo, para la cadena '715' retorna 7.
     * @param horaCompleta Una cadena con una hora, donde los minutos siempre ocupan los dos últimos caracteres
     * @return Una cantidad de horas entre 0 y 23
     */
    public static int getHoras( String horaCompleta )
    {
        int horas = Integer.parseInt( horaCompleta ) / 100;
        return horas;
    }
    
    public int getDuracion() {
    	
    	int salidaMinutos = getHoras(this.horaSalida) * 60 + getMinutos(this.horaSalida);
        int llegadaMinutos = getHoras(this.horaLlegada) * 60 + getMinutos(this.horaLlegada);

        int duracion = llegadaMinutos - salidaMinutos;

       
        if (duracion < 0) {
            duracion += 24 * 60; 
        }

        return duracion;
    	
    }

	public Aeropuerto getDestino() {
		return destino;
	}

	public Aeropuerto getOrigen() {
		return origen;
	}

	public String getHoraSalida() {
		return horaSalida;
	}

	public String getHoraLlegada() {
		return horaLlegada;
	}

	public String getCodigoRuta() {
		return codigoRuta;
	}
	
	public JSONObject toJSON () {
		JSONObject jRuta = new JSONObject();
		jRuta.put("horaSalida", getHoraSalida());
		jRuta.put("horaLlegada", getHoraLlegada());
		jRuta.put("codigo", getCodigoRuta());
		jRuta.put("origen", getOrigen().toJSON());
		jRuta.put("destino", getDestino().toJSON());
		
		return jRuta;
	}
	
	
	public static Ruta fromJSON(JSONObject jRuta) {
		String horaSalida = jRuta.getString("horaSalida");
		String horaLlegada = jRuta.getString("horaLlegada");
		String codigo = jRuta.getString("codigo");
		Aeropuerto origen = Aeropuerto.fromJSON(jRuta.getJSONObject("origen"));
		Aeropuerto destino = Aeropuerto.fromJSON(jRuta.getJSONObject("destino"));
		
		return new Ruta(origen, destino, horaSalida, horaLlegada, codigo);
		
	}

    
    
    
}
