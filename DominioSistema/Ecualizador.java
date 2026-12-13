package DominioSistema;

import javax.sound.sampled.AudioFormat;

public interface Ecualizador {
	void aplicar(GUI.Reproduccion reproduccion);
	byte[] Pro(byte[] audio,AudioFormat Audio);
	void aplicar(Reproduccion rep);
	static void cambiarEco(Rock rock) {
	}
		// TODO Auto-generated method stu
	static byte[] procesarAudio(byte[] audioOriginal, AudioFormat formatoActual, Ecualizador estrategiaActual) {
		// TODO Auto-generated method stub
		return null;
	}

}
