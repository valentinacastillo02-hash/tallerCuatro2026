package DominioSistema;

import javax.sound.sampled.AudioFormat;

public class Pop implements Ecualizador{

	@Override
	public void aplicar(Reproduccion rep) {
		// TODO Auto-generated method stub
		rep.setAgudos(1.20);
		rep.setMedios(1.40);
		rep.setGraves(0.8);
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
