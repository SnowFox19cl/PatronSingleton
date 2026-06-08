/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package App;

/**
 *
 * @author alexa
 */
public class ConexionJugadores {
    int cantidadJugadores;
    
    private static ConexionJugadores instancia = new ConexionJugadores();
   
    public static ConexionJugadores GetInstancia(){
        return instancia;
    }
    
    public void SetJugadores(int cantidadJugadores){
        this.cantidadJugadores = cantidadJugadores;
    }
    
    public void conexion(){
        System.out.println("jugadores conectados: " + cantidadJugadores);
    }
}
