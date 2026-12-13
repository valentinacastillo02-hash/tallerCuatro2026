package GUI;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;

import DominioSistema.SistemaIMPL;
import DominioSistema.cancion;

public class portada extends JPanel {
	
	

	    private BufferedImage imagen;

	    public void PanelImagen(String ruta) {

	        try {
	            imagen = ImageIO.read(new File(ruta));

	        } catch (IOException e) {
	            System.out.println("Error al cargar la imagen: " + e.getMessage());
	        }

	    }

	 
	    protected void paintComponent(Graphics g) {

	        super.paintComponent(g);

	        if (imagen != null) {

	            Image imagenEscalada = imagen.getScaledInstance(
	                getWidth(),
	                getHeight(),
	                Image.SCALE_SMOOTH
	            );

	            g.drawImage(imagenEscalada, 0, 0, this);
	        }
	    }
	}
	
