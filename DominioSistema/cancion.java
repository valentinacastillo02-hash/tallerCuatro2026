package DominioSistema;

public class cancion extends MP3{
	private String titulo;
	private String artista;
	private String genero;
	public cancion(String tipo, String titulo, String artista, String genero,String rutaSonido, String rutaPortada) {
		super(tipo,rutaSonido, rutaPortada);
		this.titulo = titulo;
		this.artista = artista;
		this.genero = genero;
	}
	public String getTitulo() {
		return titulo;
	}
	public String getArtista() {
		return artista;
	}
	public String getGenero() {
		return genero;
	}
}
