package modelo;
public class Short extends Contenido {
//Todo objeto de tipo Short ES un objeto de tipo Contenido


    public Short(String titulo, String canal, int duracionSegundos){
        super(titulo, canal, duracionSegundos);
    }

    @Override
    public void reproducir() {
       System.out.println("Reproduciendo un Short");
       System.out.println("Titulo: " + this.getTitulo());
       System.out.println("Canal: " + this.getCanal());
       System.out.println("No se puede alterar la velocidad");
    }

}
