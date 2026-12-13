package DominioSistema;

import javax.sound.sampled.AudioFormat;

public class Jazz implements Ecualizador{

	@Override
	public void aplicar(Reproduccion rep) {
		// TODO Auto-generated method stub
		rep.setAgudos(1.20);
		rep.setMedios(0.8);
		rep.setGraves(1.4);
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
