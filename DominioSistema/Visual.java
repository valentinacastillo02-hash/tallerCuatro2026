package DominioSistema;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.Clip;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.Timer;

public class Visual extends JPanel{
	private Reproduccion reproductor;
	private List<Double> historial=new ArrayList<>();
	private Timer timer=null;
	private Clip clip;
	private AudioFormat  AF;
	private byte[] DA;
	
	
	
	
	public Visual(Clip clip, AudioFormat aF, byte[] dA) {
		this.clip = clip;
		this.AF = aF;
		this.DA = dA;
		
		setBackground(Color.RED);

        timer = new Timer(30, e -> {

            if (clip != null && clip.isOpen()
                    && DA != null &&  AF != null
                    && clip.isRunning()) {

                double db = calcularDecibeles();

                historial.addLast(db);

                while (historial.size() > 100) {
                    historial.removeFirst();
                }
            }

            repaint();
        });

        timer.start();
	}
	
	public void agregarDb(double db) {
		historial.add(db);
		
		if(historial.size() > 200) {
			historial.remove(0);
		}
		repaint();//
		
		
	}
	public void reiniciarReproduccion() {
		historial.clear();
		repaint();
	}
	
	public void paintComponent(Graphics g) {
		if(historial.isEmpty()) {
			return;
		}
		
		Graphics2D Grap2=(Graphics2D) g;
		int ancho=getWidth();
		int largo=getHeight();
		
		for (int i = 0; i < historial.size(); i++) {
			
			
			int A1=(i-1)*ancho/historial.size();
			int A2=(i*ancho)/historial.size();
			
			
			int B1=(int) (largo-((historial.get(i-1)+60)*largo/60));
			int B2=(int) (largo-((historial.get(i)+60)*largo/60));
			
			g.fillRect(ancho, largo, i, i);
			Grap2.drawLine(A1,B1,A2,B2);
			
		}
	}

	public void setReproductor(Reproduccion reproductor) {
		this.reproductor = reproductor;
	}
	
	public void iniciarVición() {
		timer=new Timer(40, e-> {
			double db=calcularDecibeles();
			agregarDb(db);
		});
		timer.start();
	}
	
	
	
	public void detenerVisualizador() {
		if(timer != null) {
			timer.stop();
			
		}
	}
	
	   
	   
	    private double calcularDecibeles() {

	        int frameSize = AF.getFrameSize();
	        int canales = AF.getChannels();

	        // Posición actual del Clip expresada en bytes
	        int posicion = clip.getFramePosition() * frameSize;

	        // Ventana de aproximadamente 30 milisegundos
	        int framesVentana =
	                Math.max(1, (int) (AF.getFrameRate() * 0.03));

	        int bytesVentana = framesVentana * frameSize;

	        int fin = Math.min(posicion + bytesVentana,
	                           DA.length);

	        if (posicion < 0 || posicion >= fin) {
	            return -60;
	        }

	        double sumaCuadrados = 0;
	        int cantidadMuestras = 0;

	        // Leer muestras PCM de 16 bits, little-endian
	        for (int i = posicion; i + 1 < fin; i += 2) {

	            short muestra = (short) (
	                ((DA[i + 1] & 0xFF) << 8)
	                | (DA[i] & 0xFF)
	            );

	            sumaCuadrados += muestra * (double) muestra;
	            cantidadMuestras++;
	        }

	        if (cantidadMuestras == 0) {
	            return -60;
	        }

	        // RMS
	        double rms = Math.sqrt(
	            sumaCuadrados / cantidadMuestras
	        );

	        if (rms == 0) {
	            return -60;
	        }

	        // Conversión a decibeles
	        double db = 20 * Math.log10(rms / 32768.0);

	        // Limitar entre -60 y 0 dB
	        return Math.max(-60, Math.min(0, db));
	    }

	    
	}
