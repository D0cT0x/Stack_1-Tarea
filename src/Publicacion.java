public class Publicacion {

    private int cosdigo;
    protected String titulo;
    private String mensaje;

    public Publicacion(int cosdigo, String titulo, String mensaje) {
        this.cosdigo = cosdigo;
        this.titulo = titulo;
        this.mensaje = mensaje;
    }

    public int getCosdigo() {
        return cosdigo;
    }

    public void setCosdigo(int cosdigo) {
        this.cosdigo = cosdigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public String toString() {
        return "Publicación " +
                "cosdigo: " + cosdigo +
                ", título: " + titulo +
                ", mensaje: " + mensaje + "\n" ;
    }
}
