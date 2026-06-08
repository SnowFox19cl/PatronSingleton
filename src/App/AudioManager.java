/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package App;

/**
 *
 * @author alexa
 */
public class AudioManager {
   String reproductor;
    private static AudioManager instancia = new AudioManager();
    
    
    public static AudioManager GetInstancia(){
        return instancia;
    }
    
    public void SetAudio(String reproductor){
        this.reproductor = reproductor;
    }
    
    public void reproducir(){
        System.out.println("reproductor " + reproductor + " iniciado correctamente");
    }
}
