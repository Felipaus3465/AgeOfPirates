package ageofpirates.Factory;

import ageofpirates.Sea;
import java.io.IOException;
import java.io.Serializable;
import java.util.concurrent.ThreadLocalRandom;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 *
 * @author Jasson
 */
public class WitchTemple extends Factory implements Serializable  {
    public ThreadCrono crono;
    Sea sea;
    int type;
    public WitchTemple(Sea sea) {
        super("WitchTemple",2500,"1x2",6);
        crono = new ThreadCrono(this);
        crono.start();
        this.sea=sea;
        
    }
    
    
    public void shield() throws IOException{
        int qtyShields= ThreadLocalRandom.current().nextInt(2, 5);
        sea.qtyShields+=qtyShields;
        sea.player.salida.writeInt(18);
        sea.player.salida.writeInt(qtyShields);
        sea.player.salida.writeInt(sea.numeroJugador);
    }
    
}
