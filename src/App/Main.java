/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package App;

/**
 *
 * @author alexa
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Config c1 = Config.getInstancia();
        Config c2 = Config.getInstancia();
        
        
        c1.SetIdioma("aleman");
        c2.mostrarIdioma();
        System.out.println(c1 == c2);
        
        AudioManager audio1 = AudioManager.GetInstancia();
        AudioManager audio2 = AudioManager.GetInstancia();
        
        
        audio1.SetAudio("Apple Music");
        audio2.reproducir();
        System.out.println(audio1 == audio2);
        
        ConexionJugadores a1 = ConexionJugadores.GetInstancia();
        ConexionJugadores a2 = ConexionJugadores.GetInstancia();
        
        a1.SetJugadores(200);
        a2.conexion();
       
        System.out.println(a1 == a2);
        
        
    }
    
}
