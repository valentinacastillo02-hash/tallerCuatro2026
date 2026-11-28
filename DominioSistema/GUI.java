package DominioSistema;

import java.awt.BorderLayout;
import java.awt.Component;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class GUI {
	public void crearGUI() {
		// Se crea  la ventana de interfaz grafica
		JFrame ventana=new JFrame("Mi ventana");
		
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setSize(300, 400);
		ventana.getContentPane().add(createGUI());
		ventana.setVisible(true);
		
	}

	private Component createGUI() {
		// Se crean y ubican los botones
		JPanel mainPanel = new JPanel (new BorderLayout());
		JButton button1 =new JButton("Biblioteca");
		JButton button2 = new JButton(" Creador de Playlists");
		JButton button3 = new JButton("Reproductor");
		JButton button4= new JButton("Ecualizador");
		JButton button5=new JButton("Wrapped (Estadísticas)");
		
		
		
		mainPanel.add(button1,BorderLayout.NORTH);
		mainPanel.add(button2,BorderLayout.CENTER);
		mainPanel.add(button3, BorderLayout.SOUTH);
		return null;
	}

}

