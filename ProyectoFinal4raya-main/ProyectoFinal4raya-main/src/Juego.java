import java.util.Scanner;
import java.util.Random;

public class Juego {
    private Tablero tablero;
    private Ranking ranking;
    private Scanner scanner;
    
    // Gestión de turnos mediante estructura FIFO propia
    private Cola colaTurnos;     

    // Historial de movimientos mediante estructura LIFO propia
    private Pila pilaHistorial; 

    private final String JUGADOR_1 = "JUGADOR 1";
    private String JUGADOR_2 = "MAQUINA"; 
    private final char FICHA_J1 = 'X';
    private final char FICHA_J2 = 'O';

    public Juego() {
        tablero = new Tablero();
        ranking = new Ranking();
        scanner = new Scanner(System.in);
        
        colaTurnos = new Cola();
        pilaHistorial = new Pila();
    }

    public void iniciar() {
        System.out.println("=== CONECTA 4 ===");
        System.out.println("1. Jugador vs Jugador");
        System.out.println("2. Jugador vs Maquina");
        System.out.print("Seleccione modo: ");
        int opcion = scanner.nextInt();

        if (opcion == 1) {
            JUGADOR_2 = "JUGADOR 2";
        }

        // Cola inicial para establecer la secuencia de juego
        colaTurnos.encolar(JUGADOR_1);
        colaTurnos.encolar(JUGADOR_2);

        boolean juegoTerminado = false;
        int totalMovimientos = 0;

        tablero.dibujar();

        while (!juegoTerminado) {
            // Recuperación del turno
            // Para tratar el dato como texto y no como objeto genérico
            String turnoActual = (String) colaTurnos.desencolar();
            
            char fichaActual = (turnoActual.equals(JUGADOR_1)) ? FICHA_J1 : FICHA_J2;
            boolean movimientoValido = false;

            if (turnoActual.equals("MAQUINA")) {
                movimientoValido = turnoMaquina(fichaActual);
            } else {
                System.out.println("Turno de: " + turnoActual + " (" + fichaActual + ")");
                movimientoValido = turnoHumano(fichaActual);
            }

            if (movimientoValido) {
                totalMovimientos++;
                tablero.dibujar();

                if (tablero.hayVictoria(fichaActual)) {
                    System.out.println("🏆 VICTORIA DE " + turnoActual + " 🏆");
                    juegoTerminado = true;
                } 
                else if (tablero.estaLleno()) {
                    System.out.println("Empate técnico");
                    juegoTerminado = true;
                } 
                else {
                    // Mecanismo de rotación:
                    // Si el jugador no ha ganado, vuelve al final de la cola
                    // para garantizar que vuelva a tener turno después del oponente
                    colaTurnos.encolar(turnoActual);
                }
            } else {
                // Mantener el turno ante jugada inválida
                colaTurnos.encolar(turnoActual);
            }
        }
        
        System.out.println("\n--- Estadísticas ---");
        System.out.println("Movimientos totales: " + totalMovimientos);
        
        ranking.ordenarPuntuaciones(); 
        ranking.mostrar();
        
        if (ranking.esRecord(totalMovimientos)) {
            System.out.println("Resultado coincide con un récord");
        }
    }

    private boolean turnoHumano(char ficha) {
        System.out.print("Columna (0-6) o -1 para DESHACER: ");
        int col = scanner.nextInt();

        if (col == -1) {
            if (pilaHistorial.estaVacia()) {
                System.out.println("No hay historial disponible");
                return false; 
            }
            
            // Se recupera el estado anterior del juego
            int ultimaCol = (int) pilaHistorial.desapilar();
            tablero.quitarFicha(ultimaCol);
            System.out.println("⏪ Movimiento deshecho");
            
            return false;
        }

        if (tablero.soltarFicha(col, ficha)) {
            // Se almacena la acción en la pila para poder deshacer
            pilaHistorial.apilar(col);
            return true;
        } else {
            System.out.println("Columna llena o no válida");
            return turnoHumano(ficha);
        }
    }

    private boolean turnoMaquina(char ficha) {
        System.out.println("Calculando jugada...");
        try { Thread.sleep(800); } catch (Exception e) {} 

        Random rand = new Random();
        int col;
        boolean valida = false;

        do {
            col = rand.nextInt(tablero.getColumnas());
            valida = tablero.esColumnaValida(col);
        } while (!valida);

        tablero.soltarFicha(col, ficha);
        pilaHistorial.apilar(col); 
        return true;
    }
}