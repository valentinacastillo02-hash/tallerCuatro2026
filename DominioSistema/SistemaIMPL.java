package DominioSistema;

import java.util.ArrayList;
import java.util.List;

import GUI.GUI;

public class SistemaIMPL implements Sistema{
	private List<PlayList> playlist=new ArrayList<>();
	private static SistemaIMPL Instance =null;
	static GUI i=new GUI(Instance);
	static ArrayList<MP3> Biblioteca=new ArrayList<>();
	static List<cancion> listacanciones=new ArrayList<>();
	static List<podcast> Podcast=new ArrayList<>();
	public static int minutosReproducidos=0;
	private  List<cancion> HistorialEscuchada=new ArrayList();
	private  List<cancion> HistorialSaltada=new ArrayList();
	private static String artistaFavorito="";
	private static String generoFDavorito="";
	static Factory fabrica=new Factory();
	private SistemaIMPL() {}
	
	
	@Override
	public void abrirPrograma() {
		// TODO Auto-generated method stub
		i.crearGUI();
	}
	
	public PlayList crearPlayList(String nombre) {
			PlayList p=new PlayList(nombre); 
			playlist.add(p);
			return p;
	}
	
	public List<PlayList> getPlayList(){
		return playlist;
	}
	
	public static SistemaIMPL getInstance() {
		if(Instance == null) {
			return Instance= new SistemaIMPL();
		}
		return Instance;
		
	}
	
	public List<cancion> obtenerCanciones(){
		List<cancion> resultadospuntoDos= new ArrayList();
		for(MP3 m: Biblioteca) {
			if(m instanceof cancion) {
				resultadospuntoDos.add((cancion) m);
				
			}
		}
		return resultadospuntoDos;
		
	}

	public void crearCosas(String[] partes) {
		// Se define las partes y se crea el método dependiendo del tipo objeto a crear.
		String tipo=partes[0];
		if(tipo.equalsIgnoreCase("cancion")) {
			crearCancion(partes);
		}else {
			if(tipo.equalsIgnoreCase("podcast")) {
				crearPodcast(partes);
			}else {
				System.out.println("Linea vacía:");
			}
		}
		
		
	}

	private String crearPodcast(String[] partes) {
		// Definir partes, crear podcast y se agrega a la lista
		String tipo=partes[0];
		String tituloEpisodio=partes[1];
		String nombrePodcast=partes[2];
		int numeroEpisodio=0;
		try {
		numeroEpisodio=Integer.parseInt(partes[3]);
		}catch(Exception e) {
			return "formato no valido";
		}
		String rutaSonido=partes[4];
		String rutaPortada=partes[5];
		if(numeroEpisodio<= 0 ) {
			return "El número no es válido";
		}
		podcast Podcast = fabrica.crearPodcast(tipo, tituloEpisodio, nombrePodcast, numeroEpisodio, rutaSonido, rutaPortada);
		Biblioteca.add(Podcast);
		return "";
	}

	private void crearCancion(String[] partes) {
		// Definir las partes, crear canción y agreagar a la lista
		String tipo=partes[0];
		String titulo=partes[1];
		String artista=partes[2];
		String genero=partes[3];
		String rutaSonido=partes[4];
		String rutaPortada=partes[5];
		System.out.println(rutaPortada);
		
		cancion Cancion=fabrica.crearCancion(tipo, titulo, artista, genero, rutaSonido, rutaPortada);  
		Biblioteca.add(Cancion);
		listacanciones.add(Cancion);
		
	}
	public List<cancion> obtenerCancion(){
		return listacanciones;
	}
	

	public List<cancion> buscarCancion(String criterio, String texto) {
		// Según el criterio ingresado se  busca la cancion
		List<cancion> resultado=new ArrayList<>();
		
		for(MP3 a:Biblioteca) {
			if(a instanceof cancion) {
				cancion c=(cancion) a;
				switch(criterio) {
				case "Titulo":
					if(a.getTitulo().equalsIgnoreCase(texto)) {
						resultado.add(c);
					}
					break;
				
				case "Artista":
					if(c.getArtista().equalsIgnoreCase(texto)) {
						resultado.add(c);
					}
					break;
					
				case "Género":
					if(c.getGenero().equalsIgnoreCase(texto)) {
						resultado.add(c);
					}
					break;
				}
			}
		}
		
		return resultado;
	}

	public List<podcast> buscarPodcast(String criterio, String valor) {
		// Se busca y guardan los valores según los requisitos ingresados.
		List<podcast> ListaPodcast=new ArrayList<>();
		
		for(MP3 b: Biblioteca) {
			if(b instanceof podcast) {
				podcast d=(podcast) b;
				switch(criterio) {
				case "TÍtulo Episodio":
					if(b.getTitulo().equalsIgnoreCase(valor)) {
						ListaPodcast.add(d);
					}
					break;
				case "Nombre Podcast":
					if(d.getNombrePodcast().equalsIgnoreCase(valor)) {
						ListaPodcast.add(d);
						
					}
					break;
				
				case "Numero Episodio":
					int valores=Integer.parseInt(valor);
					if(d.getNumEpisodio() == valores) {
						ListaPodcast.add(d);
					}
					break;
				}
			}
			
		}
		
		return ListaPodcast;
	}
	
	public PlayList buscarPlaylist(String nombre) {
		for(PlayList p: playlist) {
			if(p.getNombre().equalsIgnoreCase(nombre)) {
			return p;
			}
		}
		return null;
	}
	
	public cancion buscarCancion(String titulo) {
		for(cancion c: listacanciones) {
			if(c.getTitulo().equalsIgnoreCase(titulo)) {
				return c;
			}
			
		}
		return null;
	}

	public void agregarCancionAPlayList(String nombre, String titulo) {
		// TODO Auto-generated method stub
		PlayList P=buscarPlaylist(nombre); 
		cancion C= buscarCancion(titulo);
		System.out.println("PlayList "+P.getNombre());
		System.out.println("Cancion:" +C.getTitulo());
		if(P!= null && C!=null) {
			P.agregarCanciones(C);
			System.out.println(C.getTitulo());
			
		}
	}

	public String copiarPlaylistMostrar(String plailisdt) {
		// Se genera una copia de nombres de las canciones
		PlayList a=null;
		for (int i = 0; i < playlist.size(); i++) {
			if(playlist.get(i).getNombre().equalsIgnoreCase(plailisdt)) {
				a=playlist.get(i);
			}
		}
		if(a==null) {
			return "PlayList no encontrado,";
		}else {
			System.out.println("PlayList encontrada" + a.getNombre()
			+"Cantidad de canciones: "+ a.getListacanciones().size());
		}
		String Listado="";
		List<cancion> listaRevisar=a.getListacanciones();
		for(cancion c:listaRevisar) {
			System.out.println(c.getTitulo());
			Listado+="Título: "+ c.getTitulo()
					+"Artista: "+c.getArtista()
					+"Genero: " + c.getGenero() +"\n";
		}
		return Listado;
	}

	public void Registrarreproduccion(cancion cancionActual) {
		// TODO Auto-generated method stub
		minutosReproducidos +=((cancionActual.getDuracion())/60);
		HistorialEscuchada.add(cancionActual);
	}
	
	public void registrarSaltadas(cancion cancionActual) {
		HistorialSaltada.add(cancionActual);
	}
	
	public cancion cancionMasEscuchada() {
		int mayor=0;
		
		cancion Resultado=new cancion(null, null, null, null, null, null);
		
		for(cancion c1: HistorialEscuchada) {
			int contador = 0;
			
			for(cancion c2: HistorialEscuchada) {
				
				if(c1.getTitulo().equalsIgnoreCase(c2.getTitulo())) {
					contador++; 
				}
			}
			
			if(contador > mayor) {
				mayor=contador;
				Resultado=c1;
			}
		}
		return Resultado;
	}
	
	public cancion cancionMasSaltada() {
		int mayor=0;
		
		cancion Resultado=new cancion(null, null, null, null, null, null);
		
		for(cancion c1: HistorialSaltada) {
			int contador = 0;
			
			for(cancion c2: HistorialSaltada) {
				
				if(c1.getTitulo().equalsIgnoreCase(c2.getTitulo())) {
					contador++; 
				}
			}
			
			if(contador > mayor) {
				mayor=contador;
				Resultado=c1;
			}
		}
		return Resultado;
	}
	
	public String  ArtistaMasEscuchado() {
		int mayor=0;
		
		
		
		for(cancion c1: HistorialEscuchada) {
			int contador = 0;
			
			for(cancion c2: HistorialEscuchada) {
				
				if(c1.getArtista().equalsIgnoreCase(c2.getArtista())) {
					contador++; 
				}
			}
			
			if(contador > mayor) {
				mayor=contador;
				artistaFavorito = c1.getArtista();
			}
		}
		return artistaFavorito;
	}
	
	public String  generoEscuchado() {
		int mayor=0;
		for(cancion c1: HistorialEscuchada) {
			int contador = 0;
			
			for(cancion c2: HistorialEscuchada) {
				
				if(c1.getGenero().equalsIgnoreCase(c2.getGenero())) {
					contador++; 
				}
			}
			
			if(contador > mayor) {
				mayor=contador;
				generoFDavorito = c1.getGenero();
			}
		}
		return generoFDavorito;
	}
	
	
}
