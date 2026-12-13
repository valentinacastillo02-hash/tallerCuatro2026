package DominioSistema;

public class Factory {
	public  cancion crearCancion(String tipo,String  titulo,String artista,String genero,String rutaSonido,String rutaPortada) {
		return new cancion(tipo,titulo,artista,genero,rutaSonido,rutaPortada);
		
	}
	
	public podcast crearPodcast(String tipo,String tituloEpisodio,String nombrePodcast,int numeroEpisodio,String rutaSonido,String rutaPortada) {
		return new podcast(tipo,tituloEpisodio,nombrePodcast,numeroEpisodio,rutaSonido,rutaPortada);
	}

}
