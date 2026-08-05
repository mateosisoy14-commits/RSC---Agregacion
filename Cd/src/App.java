public class App {
    public static void main(String[] args) throws Exception {
        Jugador p1 = new Jugador("messi");
        Equipo fcp1 = new Equipo("Barcelona", p1);

        System.out.println(fcp1.getnombre() + " - " + fcp1.getjugador().getnombre());
    }
}
