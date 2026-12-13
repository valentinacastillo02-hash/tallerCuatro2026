package DominioSistema;

public class visitorIMPL implements Visitor{

	@Override
	public void visitarcancion(cancion can) {
		// TODO Auto-generated method stub
		 System.out.println("Canción: " + can.getTitulo());
	        System.out.println("Artista: " + can.getArtista());
	        System.out.println("Género: " + can.getGenero());
	}

	@Override
	public void visitarpodcast(podcast podcast) {
		// TODO Auto-generated method stub
		 System.out.println("Episodio: " + podcast.getTitulo());
	        System.out.println("Podcast: " + podcast.getNombrePodcast());
	        System.out.println("Número: " + podcast.getNumEpisodio());
	}

}
