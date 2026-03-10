public class Ranking {
    private int[] puntuaciones;

    public Ranking() {
        puntuaciones = new int[] { 42, 10, 7, 25, 15, 8 };
    }

    // Ordenación por Inserción
    public void ordenarPuntuaciones() {
        System.out.println("--- Ejecutando Insertion Sort ---");
        int n = puntuaciones.length;
        for (int i = 1; i < n; i++) {
            int clave = puntuaciones[i];
            int j = i - 1;

            while (j >= 0 && puntuaciones[j] > clave) {
                puntuaciones[j + 1] = puntuaciones[j];
                j = j - 1;
            }
            puntuaciones[j + 1] = clave;
        }
    }

    // Búsqueda Binaria
    public boolean esRecord(int misPuntos) {
        int inicio = 0;
        int fin = puntuaciones.length - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;

            if (puntuaciones[medio] == misPuntos) {
                return true;
            }
            if (puntuaciones[medio] < misPuntos) {
                inicio = medio + 1; 
            } else {
                fin = medio - 1;
            }
        }
        return false;
    }

    public void mostrar() {
        System.out.print("Tabla de Récords: ");
        for (int p : puntuaciones) {
            System.out.print("[" + p + "] ");
        }
        System.out.println();
    }
}