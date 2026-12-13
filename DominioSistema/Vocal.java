package DominioSistema;

import javax.sound.sampled.AudioFormat;

public class Vocal implements Ecualizador{

	@Override
	public void aplicar(Reproduccion rep) {
		// TODO Auto-generated method stub
		rep.setAgudos(0.8);
		rep.setMedios(1.60);
		rep.setGraves(0.6);
	}

	@Override
	public byte[] Pro(byte[] audio, AudioFormat Audio) {
		// TODO Auto-generated method stub
		return audio;
	}

	@Override
	public void aplicar(GUI.Reproduccion reproduccion) {
		// TODO Auto-generated method stub
		
	}
}
