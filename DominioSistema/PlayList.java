import java.util.ArrayList;
import java.util.List;

public class PlayList {
	private String nombre;
	private List<cancion> listacanciones;
	public PlayList(String nombre) {
		
		this.nombre = nombre;
		this.listacanciones = new ArrayList<>();
	}
	public String getNombre() {
		return nombre;
	}
	public List<cancion> getListacanciones() {
		return listacanciones;
	}
	
	public void agregarCanciones(cancion c) {
		listacanciones.add(c);
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
}
