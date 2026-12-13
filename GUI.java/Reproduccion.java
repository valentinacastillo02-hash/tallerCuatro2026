package GUI;

package DominioSistema;

import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JProgressBar;

public class Reproduccion {
	private Ecualizador estra;
	private double graves;
	private double agudos;
	private double medios;
	private static byte[] bloquesAudio;
	private static AudioFormat formato;
	private static Clip clip;
	private static Visual v = new Visual();
	private static Ecualizador actual = null;
	private static long pausar=0;
	private int indiceActual = 0;
	private PlayList lista;
	private JProgressBar Barra;
	
	 
	public Ecualizador getEstra() {
		return estra;
	}
	public void setGraves(double graves) {
		this.graves = graves;
	}
	public void setAgudos(double agudos) {
		this.agudos = agudos;
	}
	public void setMedios(double medios) {
		this.medios = medios;
	}
	
	public void aplicarpresen() {
		if(estra!= null) {
			estra.aplicar(this);
		}
	}
	public byte[] getBloquesAudio() {
		return bloquesAudio;
	}
	public AudioFormat getFormato() {
		return formato;
	}

	
	
	public int getProgreso() {
		double actual=clip.getMicrosecondPosition();//Se llama a la posicion en la que se encuentra la reproduccion
		double total = clip.getMicrosecondLength();//SE LLAMA A LA DURACION COMPLETA DEL CLIP
		
		return (int)((actual*100)/total);//SE CALCULA EL PROMEDIO DE LO QUE LLEVA REPRODUCIDO
	}
	


	
	public long getPocisionActual(){
		return clip.getMicrosecondPosition();
	}
	public void aplicarpresen() {
		if(estra!= null) {
			estra.aplicar(this);
		}
	}
	public byte[] getBloquesAudio() {
		return bloquesAudio;
	}
	public AudioFormat getFormato() {
		return formato;
	}
	public Clip getClip() {
		return clip;
	}
	

	public int getProgreso() {
		double actual=clip.getMicrosecondPosition();
		double total = clip.getMicrosecondLength();
		
		return (int)((actual*100)/total);
	}
	

	public int getFrameActual() {
		return clip.getFramePosition();
	}
	
	public long getPocisionActual(){
		return clip.getMicrosecondPosition();
	}
	

	

}
