public class Equipo {

    private String nombre;
    private Jugador jugador;

    public Equipo(String nombre, Jugador jugador) {
        this.nombre = nombre;
        this.jugador = jugador;
    }

    public String getnombre() {
        return nombre;
    }

    public void setnombre(String nombre) {
        this.nombre = nombre;
    }

    public Jugador getjugador() {
        return jugador;
    }

    public void setjugador(Jugador jugador) {
        this.jugador = jugador;
    }
}
