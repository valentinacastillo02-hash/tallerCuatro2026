package DominioSistema;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class GUI {
	public  static SistemaIMPL sistemMa=new SistemaIMPL();
	
	public GUI(SistemaIMPL sistema) {
		this.sistemMa=sistema;
	}
	
	public static void crearGUI() {
		// Se crea  la ventana de interfaz grafica
		JFrame ventana=new JFrame("Mi ventana");
		
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setSize(300, 400);
		ventana.getContentPane().add(createGUI());
		ventana.setVisible(true);
		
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
		JButton button4= new JButton("Ecualizador");
		JButton button5=new JButton("Wrapped (Estadísticas)");
		
		
		
		botonera.add(button1);
		botonera.add(button2);
		botonera.add(button3);
		botonera.add(button4);
		botonera.add(button5);
		
		mainPanel.add(botonera,BorderLayout.NORTH);
		mainPanel.add(panelCentral,BorderLayout.CENTER);
		return mainPanel;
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
		// Se crea el boton  y se le agrega  una accion
		//JButton b= new JButton("Reproductor"); 
		//b.addActionListener(e->{
			//JOptionPane.showMessageDialog(null, "Hola");
			//panelCentral.add(new JLabel("Imagen"));
			//panelCentral.revalidate();
		//});
		//return b;


		JButton b =new JButton("Reproductor");
		b.addActionListener(e->{
		String nombrePlayList = JOptionPane.showInputDialog("Ingrese el nombre del PlayList");
		PlayList A=sistemMa.buscarPlaylist(nombrePlayList);
		
		if(A != null) {
			reproducirPlayList(A,panelCentral);
		}else {
			JOptionPane.showMessageDialog(null, "PlayList no encontrada");
		}
		
		});
		
		return b;
		
	}

	private static void reproducirPlayList(PlayList a, JPanel panelCentral) {
		// TODO Auto-generated method stub
		if(a.getListacanciones().isEmpty()) {
			JOptionPane.showMessageDialog(null, "No hay canciones en el playList");
			
		}
		List<cancion> aRep=a.getListacanciones();
		cancion cancionActual=aRep.get(0);
		mostrarPortal(cancionActual,panelCentral);
		mostrarAudio(cancionActual);
		
		
	}

	private static void mostrarAudio(cancion cancionActual) {
		// TODO Auto-generated method stub
		
	}

	private static void mostrarPortal(cancion cancionActual, JPanel panelCentral) {
		// TODO Auto-generated method stub
		ImageIcon  imagen= new ImageIcon(cancionActual.getRutaPortada());
		JLabel portada=new JLabel(imagen);
		
		panelCentral.removeAll();
		panelCentral.add(portada);
		panelCentral.revalidate();
		panelCentral.repaint();
	}

	

}
