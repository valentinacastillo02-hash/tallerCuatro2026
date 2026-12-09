package LogicaApp;
//Valentina Castillo - Carrera: ITI- RUT:15.166.692-2
import java.io.File;
import java.util.Scanner;

import DominioSistema.GUI;
import DominioSistema.SistemaIMPL;

public class App {
	static SistemaIMPL Sist=null;
	static GUI GUIInstancia=null;;
	
	public static void main(String[] args) {
		Sist=Sist.getInstance();
		GUIInstancia=new GUI(Sist);
		menu();
	}

	private static void menu() {
		// TODO Auto-generated method stub
		Sist=Sist.getInstance();
		lecturaArchivo();
		GUI.crearGUI();
		//Sist.abrirPrograma();
	}

	private static void lecturaArchivo() {
		// Lectura Archivos.
		File file = new File("biblioteca.txt");
		Scanner scanner=null;
		try {
			scanner=new Scanner(file);
		}catch(Exception e) {
			System.out.println("Error en Lectura de archivos");
		}
		while(scanner.hasNextLine()) {
			String Linea=scanner.nextLine();
			if(Linea.trim().isEmpty()) {
				continue;
			}else {
				String[] Partes=Linea.split(";");
				Sist.crearCosas(Partes);
			}
			
			
		}
		
		
		
	}

}

