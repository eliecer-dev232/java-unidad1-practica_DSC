import modelo.Publicidad;
import modelo.Short;
import modelo.Video;
import service.ReproduccionService;

public class Main {
    public static void main(String[] args) {
        Video v1 = new Video("aprendiendo POO", "Dev Senior", 3456);


        Video v2 = new Video();

        Short sh1 = new Short("tips de java", "Dev Senior", 45);


        Publicidad p1 = new Publicidad("Banco Nacional", "Canal publico", 30);

        ReproduccionService reproductor = new ReproduccionService();

        //reproductor.reproducirContenido(sh1);
       // reproductor.reproducirContenido(v1);
        reproductor.reproducirContenido(p1);
    }
}
