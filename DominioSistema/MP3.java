package DominioSistema;

public class MP3 {
	protected String tipo;
	private String rutaSonido;
	private String rutaPortada;
	public MP3(String tipos,String rutaSonido, String rutaPortada) {
		this.tipo=tipos;
		this.rutaSonido = rutaSonido;
		this.rutaPortada = rutaPortada;
	}
	public String getRutaSonido() {
		return rutaSonido;
	}
	public String getRutaPortada() {
		return rutaPortada;
	}
	public String getTipo() {
		return tipo;
	}
	
}
