package modelo;
public abstract class Contenido{

    //atributos
    private String titulo;
    private String descripcion;
    private String canal;
    private int duracionSegundos;
    private int reproducciones;

    //constructor por defecto. para poder crear objetos sin pasarle valor.
    
    
    public Contenido(){}

    public Contenido(String titulo){
        this.titulo = titulo;
        this.descripcion = "";
        this.canal = "";
        this.duracionSegundos = 0;
    }
    
    
    public Contenido(String titulo, String descripcion, String canal, int duracionSegundos){
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.canal = canal;
        this.duracionSegundos = duracionSegundos;
        this.reproducciones = 0;
    }

    public Contenido(String titulo, String canal, int duracionSegundos){
        this.titulo = titulo;
        this.descripcion = "";
        this.canal = canal;
        this.duracionSegundos = duracionSegundos;
        this.reproducciones = 0;
    }

    public String getTitulo(){
        return this.titulo;
    }
    
    public String getDescripcion(){
        return this.descripcion;
    }

    public String getCanal(){
        return this.canal;
    }

    public int getDuracion(){
        return this.duracionSegundos;
    } 

    public void setDuracion(int segundos){
        if(segundos > 0){
            this.duracionSegundos = segundos;
        }
    }

    public int getReproducciones(){
        return this.reproducciones;
    }

    //le indica a las clases hijas: ustedes desarrollen la forma en que se debe reproducir.
    public abstract void reproducir();





}