package DominioSistema;

import javax.sound.sampled.AudioFormat;

public class Rock implements Ecualizador{

	@Override
	public void aplicar(Reproduccion rep) {
		// TODO Auto-generated method stub
		rep.setAgudos(1.60);
		rep.setMedios(0.7);
		rep.setGraves(1.80);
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
