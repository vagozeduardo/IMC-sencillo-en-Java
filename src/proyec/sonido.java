package proyec;

import java.applet.Applet;
import java.applet.AudioClip;

public class sonido {
    
    
    AudioClip bien = Applet.newAudioClip(sonido.class.getResource("/IMAGENES/normal.wav"));
    AudioClip alerta = Applet.newAudioClip(sonido.class.getResource("/IMAGENES/erro.wav"));
   AudioClip bajo = Applet.newAudioClip(sonido.class.getResource("/IMAGENES/bajo-peso.wav"));
   AudioClip sobre = Applet.newAudioClip(sonido.class.getResource("/IMAGENES/sobrepeso.wav"));
   AudioClip e1 = Applet.newAudioClip(sonido.class.getResource("/IMAGENES/1°.wav"));
   AudioClip e2 = Applet.newAudioClip(sonido.class.getResource("/IMAGENES/2°.wav"));
   AudioClip e3 = Applet.newAudioClip(sonido.class.getResource("/IMAGENES/3°.wav"));
    
    
}
