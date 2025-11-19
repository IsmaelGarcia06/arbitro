import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce el número de jugadores (máximo 8): ");
        int numeroJugadores = scanner.nextInt();

        if (numeroJugadores > 8 || numeroJugadores < 1) {
            System.out.println("El número de jugadores debe estar entre 1 y 8");
            scanner.close();
            return;
        }

        Arbitro arbitro = new Arbitro(numeroJugadores);

        Jugador[] jugadores = new Jugador[numeroJugadores];
        for (int i = 0; i < numeroJugadores; i++) {
            jugadores[i] = new Jugador(i + 1, arbitro);
            jugadores[i].start();
        }
        for (int i = 0; i < numeroJugadores; i++) {
            try {
                jugadores[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        scanner.close();
        System.out.println("\n--- Juego finalizado ---");
    }
}