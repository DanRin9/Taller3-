package uniandes.dpoo.aerolinea.persistencia;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.io.File;

import org.json.JSONArray;
import org.json.JSONObject;

import uniandes.dpoo.aerolinea.exceptions.InformacionInconsistenteException;
import uniandes.dpoo.aerolinea.modelo.Aerolinea;
import uniandes.dpoo.aerolinea.modelo.Aeropuerto;
import uniandes.dpoo.aerolinea.modelo.Avion;
import uniandes.dpoo.aerolinea.modelo.Ruta;
import uniandes.dpoo.aerolinea.modelo.Vuelo;

public class PersistenciaAerolineaJson implements IPersistenciaAerolinea{
	
	public static final String  NOMBRE = "nombre";
	public static final String  CAPACIDAD = "capacidad";
	public static final String  HORA_SALIDA = "horaSalida";
	public static final String  HORA_LLEGADA = "horaLlegada";
	public static final String  CODIGO = "codigo";
	public static final String  ORIGEN = "origen";
	public static final String  DESTINO = "destino";
	public static final String  DURACION = "duracion";
	private static final String NOMBRE_CIUDAD = "nombreCiudad";
	private static final String LATITUD = "latitud";
	private static final String LONGITUD = "longitud";
	private static final String FECHA = "fecha";
	private static final String CODIGO_RUTA = "codigoRuta";
	
	

	@Override
	public void cargarAerolinea(String archivo, Aerolinea aerolinea) throws IOException, InformacionInconsistenteException {
		// TODO Auto-generated method stub
		String content = new String (Files.readAllBytes(new File (archivo).toPath()));
		JSONObject json = new JSONObject (content);
		
		cargarAviones (aerolinea, json.getJSONArray("Aviones"));
		cargarVuelos(aerolinea, json.getJSONArray("Vuelos"));
		cargarRutasyAeros(aerolinea, json.getJSONArray("Rutas"));	
		
		
		
		
	}
	
	private void cargarAviones(Aerolinea aerolinea, JSONArray jAviones) {
		
		int numAviones = jAviones.length();
		for (int i = 0; i < numAviones; i++) {
			JSONObject avion = jAviones.getJSONObject(i);
			aerolinea.agregarAvion(Avion.fromJSON(avion));
			
		}
	}
	
	public void cargarVuelos(Aerolinea aerolinea, JSONArray jVuelos) {
		
		int numVuelos = jVuelos.length();
		List<Vuelo> vuelos = new LinkedList<Vuelo>();
		
		for (int i = 0; i<numVuelos;i++) {
			JSONObject vuelo = jVuelos.getJSONObject(i);
			vuelos.add(Vuelo.fromJSON(vuelo));
		}
		
		aerolinea.setVuelos(vuelos);
		
		
	}
	
	public void cargarRutasyAeros(Aerolinea aerolinea, JSONArray jRutas) {
		int numRutas = jRutas.length();
		for (int i = 0; i<numRutas;i++) {
			JSONObject jRuta = jRutas.getJSONObject(i);
			aerolinea.agregarRuta(Ruta.fromJSON(jRuta));
		}
	}
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/////////////////////////////////////////////////////////

	@Override
	public void salvarAerolinea(String archivo, Aerolinea aerolinea) throws IOException {
		// TODO Auto-generated method stub
		JSONObject jobject = new JSONObject();
		
		salvarAviones(aerolinea, jobject);
		salvarVuelos(aerolinea, jobject);
		salvarRutasYAeropuertos(aerolinea, jobject);
		
		PrintWriter pw = new PrintWriter (archivo);
		jobject.write(pw, 2, 0);
		pw.close();
	}
	
	private void salvarAviones(Aerolinea aerolinea, JSONObject jobject) {
		JSONArray jAviones = new JSONArray();
		for (Avion avion: aerolinea.getAviones()) {
			jAviones.put(avion.toJSON());
		
			
		}
		jobject.put("Aviones", jAviones);
		
	}
	
	private void salvarVuelos(Aerolinea aerolinea, JSONObject jobject) {
		JSONArray jVuelos = new JSONArray();
		for (Vuelo vuelo: aerolinea.getVuelos()) {
			jVuelos.put(vuelo.toJSON());
			
		}
		jobject.put("Vuelos", jVuelos);
		
	}
	
	private void salvarAeropuerto(Aeropuerto aeropuerto, List<String> codigos, JSONArray jobject) {
		
		if (!(codigos.contains(aeropuerto.getCodigo()))) {
			codigos.add(aeropuerto.getCodigo());
			
			jobject.put(aeropuerto.toJSON());
		}
		
	}
	
	private void salvarRutasYAeropuertos(Aerolinea aerolinea, JSONObject jobject) {
		JSONArray jRutas = new JSONArray();
		JSONArray jAeropuertos = new JSONArray();
		List<String> codigos = new ArrayList<String>();
		
		for (Ruta ruta: aerolinea.getRutas()) {
			
			
			Aeropuerto origen = ruta.getOrigen();
			Aeropuerto destino = ruta.getDestino();
			
			
			salvarAeropuerto(origen, codigos, jAeropuertos);
			salvarAeropuerto(destino, codigos, jAeropuertos);
			
			
			jRutas.put(ruta.toJSON());
			
		}
		jobject.put("Rutas", jRutas);
		jobject.put("Aeropuertos", jAeropuertos);
		
	}
	
	

}
