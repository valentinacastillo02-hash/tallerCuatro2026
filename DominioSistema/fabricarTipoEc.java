package DominioSistema;

public class fabricarTipoEc {
	
	public static Ecualizador crearEst(String Tipo) {
		switch(Tipo) {
		case "Flat":
			return new Flat();
			
			
		case "Bass Boost":
			return new BassBoost();
			
		case "High Boost":
			return new HighBoost();
			
		case "Vocal":
			return new Vocal();
					
		case "Clásica":
			return new Clásica();
		
		case "Jazz":
			return new Jazz();
		case "Pop":
			return new Pop();
		case "Rock":
			return new Rock();
		}
		
		return null;
	}

}
