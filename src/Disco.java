public class Disco {
    private String codigo;
    private String autor;
    private String titulo;
    private String genero;
    private int duracion;

    public Disco(String codigo, String autor, String titulo, String genero, int duracion){
        this.codigo=codigo;
        this.autor=autor;
        this.titulo=titulo;
        this.genero=genero;
        this.duracion=duracion;
    }

    public String getAutor() {
        return autor;
    }
    public String getCodigo() {
        return codigo;
    }
    public int getDuracion() {
        return duracion;
    }
    public String getGenero() {
        return genero;
    }
    public String getTitulo() {
        return titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    

    @Override
    public String toString() {
        return "Código: " + codigo +
               "\nAutor: " + autor +
               "\nTítulo: " + titulo +
               "\nGénero: " + genero +
               "\nDuración: " + duracion + " minutos";
    }
}
