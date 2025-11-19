public class Jugador extends Thread {
    private int idJugador;
    private Arbitro arbitro;

    public Jugador(int idJugador, Arbitro arbitro) {
        this.idJugador = idJugador;
        this.arbitro = arbitro;
    }

    @Override
    public void run() {
        while (!arbitro.isJuegoAcabado()) {
            int numeroJugado = 1 + (int)(10 * Math.random());

            boolean haGanado = arbitro.comprobarJugada(idJugador, numeroJugado);

            if (haGanado) {
                break;
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}