package GUI;

import java.awt.BorderLayout;
import java.awt.Component;
import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;

import DominioSistema.BassBoost;
import DominioSistema.Clásica;
import DominioSistema.Ecualizador;
import DominioSistema.Flat;
import DominioSistema.HighBoost;
import DominioSistema.Jazz;
import DominioSistema.PlayList;
import DominioSistema.Pop;
import DominioSistema.Reproduccion;
import DominioSistema.Rock;
import DominioSistema.SistemaIMPL;
import DominioSistema.VisitorEco;
import DominioSistema.VisteorEcoiMPL;
import DominioSistema.Visual;
import DominioSistema.cancion;
import DominioSistema.fabricarTipoEc;
import DominioSistema.podcast;

public class GUI {
	public  static SistemaIMPL sistemMa=null;
	
	private static JProgressBar  barraprogresoGUI = new JProgressBar(0,100);
	private static Visual Visualizador = new Visual();
	public static Reproduccion play=new Reproduccion();
	private static File archivo = new File("");
	public static Clip clip=null;
	public static Clip playClip=null;
	public static AudioInputStream puente=null;
	public static int contador =0;
	public static int indicecacanciones=0;
	public static VisitorEco v=new VisteorEcoiMPL();
	public GUI(SistemaIMPL sistema) {
		this.sistemMa=sistema;
	}
	
	public static void crearGUI() {
		// Se crea  la ventana de interfaz grafica
		JFrame ventana=new JFrame("Mi ventana");
		sistemMa=sistemMa.getInstance();
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setSize(300, 400);
		ventana.getContentPane().add(createGUI());
		
		ventana.setVisible(true);
		
		JFrame panelCentral=new JFrame("Pane Ecualizador");
		
	        // Panel de estilos
        JPanel panelEstilos = new JPanel();

        JButton botonRock = new JButton("Rock");

        botonRock.addActionListener(e ->{v.cambiarEco(new Rock());}
        
        	);
        JButton botonBass = new JButton("BassBoost");

        botonBass.addActionListener(e ->{v.cambiarEtco(new BassBoost());}
        
        	);

        JButton botonPop = new JButton("Pop");

        botonPop.addActionListener(e ->{v.cambiarECO( new Pop());});

        JButton botonClasica = new JButton("Clásica");

        botonClasica.addActionListener(e ->{v.cambiarEcso(new Clásica());});
        

        JButton botonHighBoost = new JButton("HighBoost");

        botonHighBoost.addActionListener(e ->{v.cambiargEcso(new HighBoost());});

        JButton botonFlat = new JButton("Flat");

        botonFlat.addActionListener(e ->{v.cambiarEcsso(new Flat());});
        JButton botonJAzz = new JButton("Pop");

        botonJAzz.addActionListener(e ->{v.cambiarEdeCO( new Jazz());});

        panelEstilos.add(botonRock);
        panelEstilos.add(botonPop);
        panelEstilos.add(botonClasica);
        panelEstilos.add(botonFlat);
        panelEstilos.add(botonJAzz); 
        panelEstilos.add(botonHighBoost);
        panelEstilos.add(botonBass);
      
        		// Panel que agrupa los controles
        JPanel panelInferior = new JPanel();

        panelInferior.setLayout(new BoxLayout(panelInferior, contador));

        
        panelInferior.add(panelEstilos);

        // Incorporar los componentes
       
        panelCentral.add(panelInferior, BorderLayout.SOUTH);

        panelCentral.setVisible(true);
    }

   
	

	private static Component createGUI() {
		// Se crean y ubican los botones
		JPanel mainPanel = new JPanel (new BorderLayout());
		JPanel botonera=new JPanel();
		botonera.setLayout(new BoxLayout(botonera,BoxLayout.Y_AXIS));
		JPanel panelCentral=new JPanel();
		
		panelCentral.setLayout(new BoxLayout(panelCentral,BoxLayout.Y_AXIS));
		JButton button1 =accederBiblioteca(panelCentral);
		JButton button2 = CreadorPlaylists(panelCentral);
		JButton button3 = crear(panelCentral);
		JButton button4= EcualizadorBotton(panelCentral);
		//JButton button5=Wrapped(panelCentral);
		
		
		
		botonera.add(button1);
		botonera.add(button2);
		botonera.add(button3);
		botonera.add(button4);
		//botonera.add(button5);
		
		//panelCentral.add(Visualizador);
		mainPanel.add(botonera,BorderLayout.NORTH);
		mainPanel.add(panelCentral,BorderLayout.CENTER);
		return mainPanel;
	}

	private static JButton Wrapped(JPanel panelCentral) {
		// TODO Auto-generated method stub
		JButton E= new JButton("Wrapped (Estadísticas)");
		
		cancion CancionmasEscuchada=sistemMa.cancionMasEscuchada();
		cancion Saltada=sistemMa.cancionMasSaltada();
		
		String muestra="Minutos Escuchados: "+ sistemMa.minutosReproducidos + "/n"
				+ "Cancion mas Escuchada: " +CancionmasEscuchada.getTitulo() + "/n"
				+ "Canción más salatda: " + Saltada.getTitulo() + "/n" 
				+ "Artista Favorito: " + sistemMa.ArtistaMasEscuchado() + "/n"
				+ "Genero Más Escuchado: " + sistemMa.generoEscuchado();
		
		JOptionPane.showMessageDialog(null, muestra,"Wrapped",JOptionPane.INFORMATION_MESSAGE);
		
		
		return E;
	}

	private static JButton EcualizadorBotton(JPanel panelCentral) {
		// TODO Auto-generated method stub
		JButton D= new JButton("Ecualizador");
		D.addActionListener(e->{
			String[] tipos = {
					"Flat",
					"BassBoost",
					"High Boost",
					"Vocal",
					"Clásica",
					"Jazz",
					"Pop",
					"Rock"
			};
			String opcion=(String) JOptionPane.showInputDialog(null,"present","Ecualizador",
					JOptionPane.QUESTION_MESSAGE,null,tipos,
					tipos[0]);
			if(opcion != null) {
				aplicarPresente(opcion);
			}
		});
		return D;
	}

	public static void aplicarPresente(String opcion) {
		// TODO Auto-generated method stub
		Ecualizador ecual = fabricarTipoEc.crearEst(opcion);
		play.setEstra(ecual);
		play.aplicarpresen();
		
		
	}

	private static JButton CreadorPlaylists(JPanel panelCentral) {
		// TODO Auto-generated method stub
		JButton c =new JButton("Crear Playlist");
		c.addActionListener(e->{
			String[] opciones= {
					"Crear Playlist",
					"Cambiar el nombre de playList",
					"mostrarcontenidoo",
					"Reproducir Playlist"
				};
			String opcion = (String) JOptionPane.showInputDialog(null,
					"Seleccione una opción:",
					"Playlist",
					JOptionPane.QUESTION_MESSAGE,
					null,
					opciones,
					opciones[0]);
			
			switch(opcion) {
			case "Crear Playlist":
				CrearPlaylist();
				break;
			
			case "Cambiar el nombre de playList":
				nombresplaylist();
				break;
				
			case "mostrarcontenidoo":
				mostrarcontenido();
				break;
				
			case "Reproducir Contenido":
				Reproducir(panelCentral);
				break;
			}
		});
		
		return c;
	}

	private static void Reproducir(JPanel panelCentral) {
		// Seleccionar la playlist que se reproducirá al precionar reproducir.
		crear(panelCentral);
		
	}

	private static void mostrarcontenido() {
		// Se muestra las playlist y su contenido.
		//List<cancion> cancionesplaylist=sistemMa.
		String listado="";
		String plailisdt=JOptionPane.showInputDialog("Nombre del  playlist: ");
		PlayList p=sistemMa.buscarPlaylist(plailisdt);
		listado=sistemMa.copiarPlaylistMostrar(plailisdt);
		
		JOptionPane.showMessageDialog(null,listado,"Listado de Canciones: ",
		JOptionPane.INFORMATION_MESSAGE);
		//tring orden=JOptionPane.showInputDialog("Mostrar contenido: " + plailisdt);
		//sist
		
	}

	private static void nombresplaylist() {
		// TODO Auto-generated method stub
		
		String nomb=JOptionPane.showInputDialog("Ingrese el nombre del PlayList a la que le cambie el nombre:");
		String nombreNuevo=JOptionPane.showInputDialog("Ingrese el nuevo nombre");
		
		(sistemMa.buscarPlaylist(nomb)).setNombre(nombreNuevo);
		
	}

	private static void CrearPlaylist() {
		// Se crea una nueva lista y se da la opcion de escoger.
		String nombre = JOptionPane.showInputDialog("Nombre PlayList: ");
		
		PlayList a=sistemMa.crearPlayList(nombre);
		int respuesta = JOptionPane.showConfirmDialog(null,"¿Desea Agregar Canciones");
		while(respuesta == JOptionPane.YES_OPTION) {
			String titulo= JOptionPane.showInputDialog("Título de la canción");
			sistemMa.agregarCancionAPlayList(nombre,titulo);
			
			respuesta=JOptionPane.showConfirmDialog(null,"¿Agregar otra opcion?");
		}
	}

	private static JButton accederBiblioteca(JPanel panelCentral) {
		// Se crea el boton de biblioteca
		JButton a= new JButton("Biblioteca");
		a.addActionListener(e-> {
			String[] tipo= {"cancion","podcast"};
			String oopcion= (String)  JOptionPane.showInputDialog(null,"¿Qué desea buscar?","Biblioteca",
					JOptionPane.QUESTION_MESSAGE,null,tipo,tipo[0]);
			if(oopcion == null) {
				return;
			}
			if(oopcion.equals("cancion")) {
				String[] Opcion={"Titulo","Artista","Género"};
				String criterio = (String) JOptionPane.showInputDialog(
						null,
						"Buscar por:",
						"Busqueda",
						JOptionPane.QUESTION_MESSAGE,
						null,
						Opcion,
						Opcion[0]); 
				String texto=JOptionPane.showInputDialog(""
						+ "Ingrese lo que se va  a buscar: ");
				
				if(texto != null) {
					List<cancion> Resultado=sistemMa.buscarCancion(criterio,texto);
					JOptionPane.showMessageDialog(null,"De encontraron"+Resultado.size()+"canciones.");
				}
			}else {
				//Programar la busqueda de podcast
				if(oopcion.equals("cancion")) {
				String[] Opcion={"TÍtulo Episodio","Nombre Podcast","Numero Episodio"};
				String criterio = (String) JOptionPane.showInputDialog(
				null,"Buscar podcast por:", "Busqueda",JOptionPane.QUESTION_MESSAGE,
				null,Opcion,Opcion[0]);
				String valor =JOptionPane.showInputDialog("Ingrese el valor a buscar: ");
				List<podcast> Encontrado=sistemMa.buscarPodcast(criterio,valor);
				}
			}
			
			});
		
		
		return a;
	}

	private static JButton crear(JPanel panelCentral) {


		JButton b =new JButton("Reproducir");
		b.addActionListener(e->{
		String nombrePlayList = JOptionPane.showInputDialog("Ingrese el nombre del PlayList");
		if(nombrePlayList == null) {
			return;
		}
		PlayList seleccionada=sistemMa.buscarPlaylist(nombrePlayList);
		List<cancion> listaCanciones= seleccionada.getListacanciones();
		
		for (int i = 0; i <seleccionada.getListacanciones().size(); i++) {
					
					archivo=new File(listaCanciones.get(i).getRutaSonido());
					if(comprobarFormato(archivo)) {
						reproducirPlayList(seleccionada,panelCentral);
					}
			
			
		}
		
		});
		
		return b;
		
	}

	private static boolean comprobarFormato(File archivo) {
		// TODO Auto-generated method stub
		String nombreArchivo=archivo.getName();
		
		String formato=nombreArchivo.substring(nombreArchivo.length()-4) ;
		if(formato.equalsIgnoreCase(".wav")) {
			return true;
		}else {
			return false;
		}
		
	
	}

	private static void reproducir(File archivo) {
		// TODO Auto-generated method stub
		try {
			puente=AudioSystem.getAudioInputStream(archivo);
			clip =AudioSystem.getClip();
			clip.open(puente);
			clip.start();
		} catch (UnsupportedAudioFileException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (LineUnavailableException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	private static void reproducirPlayList(PlayList a, JPanel panelCentral) {
		// TODO Auto-generated method stub
		if(a.getListacanciones().isEmpty()) {
			JOptionPane.showMessageDialog(null, "No hay canciones en el playList");
			return;
		}
		
		panelCentral.removeAll();
		
		JFrame ventanaReproductor = new JFrame("Reproductor"); 
		ventanaReproductor.setSize(400,500);
		ventanaReproductor.setLocationRelativeTo(null);
		ventanaReproductor.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		JPanel panelReproductor=new JPanel();
		panelReproductor.setLayout(new BoxLayout(panelReproductor,BoxLayout.Y_AXIS));
		
		
		List<cancion> aRep=a.getListacanciones();
		
		cancion cancionActual=aRep.get(0);
		//play.mostrarImagen(cancionActual, panelCentral, portada);
		JLabel portada=new JLabel();
		
		
		JPanel botones=new JPanel();
		JButton pausar=new JButton("||");
		JButton PLAY=new JButton("|>");
		JButton siguiente=new JButton(">>");
		JButton previo=new JButton("<<"); 
		botones.add(PLAY);
		botones.add(pausar);
		botones.add(siguiente);
		botones.add(previo);
		
		panelReproductor.add(botones);
		
		PLAY.addActionListener(e->{reproducir(archivo);});
		pausar.addActionListener(e->{pausar();});
		siguiente.addActionListener(e->{siguiente(aRep);});
		previo.addActionListener(e->{try {
			try {
				anterior(aRep);
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		} catch (UnsupportedAudioFileException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (LineUnavailableException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}});
		ventanaReproductor.add(panelReproductor);;
		ventanaReproductor.setVisible(true);
//		mostrarPortal(cancionActual,panelCentral);
//		JPanel controles = new JPanel();
		barraprogresoGUI.setValue(0);
		barraprogresoGUI.setBounds(0,0,429,50);
		barraprogresoGUI.setStringPainted(true);
		ventanaReproductor.add(barraprogresoGUI);
		
		reproducir(archivo);
		
		
		
		
	}

	

	private static void siguiente(List<cancion> aRep) {
		// TODO Auto-generated method stub
		if(indicecacanciones<aRep.size()) {//SE VE SI QUEDAN MAS CANCIONES ADELANTE
			indicecacanciones++;
			if(clip != null) {//SE DETIENE LA REPRODUCCION
				clip.stop();
				clip.close();
			}
			File file =new File(aRep.get(indicecacanciones).getRutaSonido());
			GUI.reproducir(file);//SE REPRODUCE LA CANCION QUE OCUPA EL PUESTO SIGUIENTE
		}
		
	}

	public static void anterior(List<cancion> aRep) throws UnsupportedAudioFileException, LineUnavailableException, IOException {
		if(indicecacanciones>0) {//Se ve si se puede seguir reproduciendo
			indicecacanciones--;
			if(clip != null) {//en caso de que existe clip se detiene y cierra
				clip.stop();
				clip.close();
			}
			File file =new File(aRep.get(indicecacanciones).getRutaSonido());
			GUI.reproducir(file);//SE LLAMA A REPRODUCIR LA CANCION ANTERIOR
		}
	}

	
	private static void pausar() {
		// TODO Auto-generated method stub
		if(clip != null) {//SE VE SI ES QUE HAY UN CLIP EXISTENTE
		if(clip.isRunning()) {//SE VE SI ES QUE ESTA ANDANDO
		try {
			playClip=clip;
			clip.stop();//sE DETIENE EL CLIP
			clip.close();//SE CIERRA EL CLIP
			puente.close();//SE DETIENE La reproduccion
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
		}
	}

	private static void visual(cancion cancionActual) {
		// Se reproduce wab;
		Visualizador.iniciarVición();
	}

	

}
