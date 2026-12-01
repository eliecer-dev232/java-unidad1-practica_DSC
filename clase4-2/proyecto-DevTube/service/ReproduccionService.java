package service;
import modelo.Contenido;

public class ReproduccionService {
    
    public void reproducirContenido(Contenido contenido){
        System.out.println("Reproductor de conenido activado");
        contenido.reproducir();
    }

}
