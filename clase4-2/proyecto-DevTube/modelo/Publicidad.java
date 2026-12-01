package modelo;
public class Publicidad  extends Contenido{

    public Publicidad(String titulo, String canal, int duracionSegundos){
        super(titulo, canal, duracionSegundos);
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo una publidad");
        System.out.println("No se puede adelantar ni retroceder");
    }
    
}
