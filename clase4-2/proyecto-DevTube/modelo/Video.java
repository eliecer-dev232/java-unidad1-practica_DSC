package modelo;
public class Video extends Contenido{
//todo Video ES un Contenido

    public Video(String titulo, String canal, int duracionSegundos){
        super(titulo, canal,duracionSegundos);
    }

    public Video(String titulo){
        super(titulo);
    }

    public Video(){}

    //este es un método que vene de la clase padre, pero su implementación
    //la decido aqui en la clase hija.
    @Override
    public void reproducir() {
       System.out.println("Reproduciendo Video");
       System.out.println("titulo: " + this.getTitulo());
       System.out.println("El video se puede ajustar en velocidades 0.5x, 1x, 2x, etc...");
    }
    

}
