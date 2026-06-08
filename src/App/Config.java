/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package App;

/**
 *
 * @author alexa
 */
public class Config {
    String idioma = "español";
    
    
    private static Config instancia = new Config();
    
    private Config(){
        
    }
    public static Config getInstancia(){
        return instancia;
    }    
    public void SetIdioma(String idioma){
        this.idioma = idioma;
    }
    public void mostrarIdioma(){
        System.out.println("idioma seleccionado: " + idioma);
    }
        
    
    
}
