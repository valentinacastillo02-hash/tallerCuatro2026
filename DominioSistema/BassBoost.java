package DominioSistema;

import javax.sound.sampled.AudioFormat;

public class BassBoost implements Ecualizador{


	@Override
	public void aplicar(Reproduccion rep) {
		// TODO Auto-generated method stub
		rep.setAgudos(1.0);
		rep.setMedios(1.0);
		rep.setGraves(2.0);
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
