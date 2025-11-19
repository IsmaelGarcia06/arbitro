public class Arbitro {
    private int numeroAdivinar;
    private int turno;
    private int numeroJugadores;
    private boolean juegoAcabado;
    private int ronda;

    public Arbitro(int numeroJugadores) {
        this.numeroJugadores = numeroJugadores;
        this.numeroAdivinar = 1 + (int)(10 * Math.random());
        this.turno = 1;
        this.juegoAcabado = false;
        this.ronda = 1;
        System.out.println("Número de jugadores: " + numeroJugadores);
        System.out.println("NÚMERO A ADIVINAR: " + numeroAdivinar);
        System.out.println("EMPIEZA EL JUGADOR: 1");
        System.out.println("\n=== RONDA 1 ===");
    }

    public int getNumeroAdivinar() {
        return numeroAdivinar;
    }

    public int getTurno() {
        return turno;
    }

    public int getNumeroJugadores() {
        return numeroJugadores;
    }

    public boolean isJuegoAcabado() {
        return juegoAcabado;
    }

    // Método sincronizado para comprobar la jugada
    public synchronized boolean comprobarJugada(int idJugador, int numero) {
        while (turno != idJugador && !juegoAcabado) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }

        if (juegoAcabado) {
            return false;
        }

        System.out.println("Jugador" + idJugador + " dice: " + numero);

        if (numero == numeroAdivinar) {
            System.out.println("¡Jugador " + idJugador + " gana, adivinó el número!");
            System.out.println("¡SE ACABÓ EL JUEGO!");
            juegoAcabado = true;
            notifyAll();
            return true;
        }

        turno = (turno % numeroJugadores) + 1;

        if (turno == 1) {
            ronda++;
            System.out.println("\n=== RONDA " + ronda + " ===");
        }

        System.out.println("Le toca a Jug" + turno);

        notifyAll();
        return false;
    }
}