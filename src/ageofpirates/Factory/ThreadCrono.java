package ageofpirates.Factory;
import java.io.IOException;
import java.io.Serializable;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;


/**
 *
 * @authors Jasson segura Jiménez & Luis Felipe Calderón 
 */
public class ThreadCrono extends Thread implements Serializable{

    public boolean isRunning = true, isPaused=false;
    protected  int segundos=30;
    protected int minutos=4;
    Mine mine;
    WitchTemple witchTemple;
    ThreadCrono(Mine mine){
        this.mine=mine;
    }
    
    ThreadCrono(WitchTemple witchTemple){
        this.witchTemple=witchTemple;
    }


    public void setIsPaused(boolean isPaused) {
        this.isPaused = isPaused;
    }

    

    public void run(){ 
        while(isRunning){
            try {
                sleep(1000);
                segundos++;
                if (segundos > 59){
                    segundos = 0;
                    minutos++;
                    if(minutos > 59){
                        minutos = 0;
                    }
                }
                if(witchTemple!=null){
                    if(minutos==5){
                        minutos=0;
                        if(new Random().nextInt(2)==0){
                           JOptionPane.showMessageDialog(null, witchTemple.sea.nomCliente+", el templo de la bruja generó un kraken");
                           String enemyName=JOptionPane.showInputDialog("Introducir el nombre del enemigo a enviar el kraken:");
                           for (int i = 0; i < witchTemple.sea.enemiesFactories.size() ; i++) {
                               if(enemyName.equals(witchTemple.sea.nameList.get(i))){
                                   witchTemple.sea.player.salida.writeInt(23);
                                   witchTemple.sea.player.salida.writeUTF(enemyName);
                               }
                           }  
                        }
                        else{
                             JOptionPane.showMessageDialog(null, witchTemple.sea.nomCliente+", el templo de la bruja generó escudos");
                           witchTemple.shield(); 
                        }                   
                    }  
                }
                else{
                    if(segundos%mine.speed==0){
                        mine.player.setIron(mine.player.getIron()+mine.quantity);
                    }
                }
                while(isPaused){
                    sleep(10);
                }
            } catch (InterruptedException ex) {
                
            } catch (IOException ex) {
                Logger.getLogger(ThreadCrono.class.getName()).log(Level.SEVERE, null, ex);
            } 
        }
    }
    
    protected boolean isStop(){
        return isRunning==false;
    }
    
    public void Stop(){
        this.isRunning=false;
    }
    public void Pause(){
        this.isPaused=true;
    }
     public void NotPause(){
        this.isPaused=false;
    }
    public void setIsRunning(boolean isRunning) {
        this.isRunning = isRunning;
    }
    
}