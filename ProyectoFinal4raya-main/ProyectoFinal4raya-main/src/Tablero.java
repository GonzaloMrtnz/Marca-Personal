public class Tablero {
    private final int FILAS = 6;
    private final int COLUMNAS = 7;
    
    // Tablero en matriz
    private char[][] tabla;

    public Tablero() {
        tabla = new char[FILAS][COLUMNAS];
        inicializarTablero();
    }

    // Relleno inicial con puntos (vacío)
    public void inicializarTablero() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                tabla[i][j] = '.';
            }
        }
    }

    public void dibujar() {
        System.out.println("\n 0 1 2 3 4 5 6");
        for (int i = 0; i < FILAS; i++) {
            System.out.print("|");
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.print(tabla[i][j] + "|");
            }
            System.out.println();
        }
        System.out.println("---------------\n");
    }

    // Lógica de gravedad simulada
    public boolean soltarFicha(int columna, char ficha) {
        if (columna < 0 || columna >= COLUMNAS) {
            return false;
        }

        for (int i = FILAS - 1; i >= 0; i--) {
            if (tabla[i][columna] == '.') {
                tabla[i][columna] = ficha;
                return true; 
            }
        }
        return false; 
    }

    // Busca la primera ocupación desde arriba para eliminarla
    // Se usa al deshacer para restaurar el estado anterior de la columna
    public void quitarFicha(int columna) {
        for (int i = 0; i < FILAS; i++) {
            if (tabla[i][columna] != '.') {
                tabla[i][columna] = '.';
                return;
            }
        }
    }

    // Condición de parada por empate
    // Basta con mirar la fila 0, ya que si esta llena no caben más fichas
    public boolean estaLleno() {
        for (int j = 0; j < COLUMNAS; j++) {
            if (tabla[0][j] == '.') return false;
        }
        return true;
    }

    public int getColumnas() {
        return COLUMNAS;
    }
    
    public boolean esColumnaValida(int c) {
        return c >= 0 && c < COLUMNAS && tabla[0][c] == '.';
    }

    // Algoritmo de verificación de victoria
    // Se restan límites en los bucles (ej: COLUMNAS - 3) para evitar
    // desbordamientos de índice al mirar 3 posiciones adelante
    public boolean hayVictoria(char ficha) {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                
                // Horizontal: Solo posible si hay espacio a la derecha
                if (j + 3 < COLUMNAS && 
                    tabla[i][j] == ficha && 
                    tabla[i][j+1] == ficha && 
                    tabla[i][j+2] == ficha && 
                    tabla[i][j+3] == ficha) return true;

                // Vertical: Solo posible si hay espacio abajo
                if (i + 3 < FILAS && 
                    tabla[i][j] == ficha && 
                    tabla[i+1][j] == ficha && 
                    tabla[i+2][j] == ficha && 
                    tabla[i+3][j] == ficha) return true;

                // Diagonal principal: Requiere espacio abajo y a la derecha
                if (i + 3 < FILAS && j + 3 < COLUMNAS && 
                    tabla[i][j] == ficha && 
                    tabla[i+1][j+1] == ficha && 
                    tabla[i+2][j+2] == ficha && 
                    tabla[i+3][j+3] == ficha) return true;

                // Diagonal inversa: Requiere espacio abajo y a la izquierda
                if (i + 3 < FILAS && j - 3 >= 0 && 
                    tabla[i][j] == ficha && 
                    tabla[i+1][j-1] == ficha && 
                    tabla[i+2][j-2] == ficha && 
                    tabla[i+3][j-3] == ficha) return true;
            }
        }
        return false;
    }
}