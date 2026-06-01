/**
 * Representa la nave del jugador. Hereda de EntidadVideojuego.
 */
public class Jugador extends EntidadVideojuego {
    private int puntuacion;

    // Usamos constantes para evitar "Magic Numbers" en el tamaño y energía inicial
    private static final int ANCHO_JUGADOR = 3;
    private static final int ALTO_JUGADOR = 3;
    private static final int ENERGIA_INICIAL = 100;

    public Jugador(int x, int y, String nombre) {
        // Llama al constructor de la clase padre (EntidadVideojuego)
        super(x, y, ANCHO_JUGADOR, ALTO_JUGADOR, nombre, ENERGIA_INICIAL);
        this.puntuacion = 0;
    }

    @Override
    public void actualizar() {
        // En un motor real aquí se actualizarían animaciones.
        // Por ahora, registramos que la nave se mantiene estable en su posición.
    }

    /**
     * Mueve al jugador por la pantalla modificando sus coordenadas de forma segura.
     */
    public void mover(int dx, int dy) {
        this.x += dx;
        this.y += dy;
        System.out.println("[SISTEMA] " + nombre + " se ha movido a la posición (" + x + ", " + y + ")");
    }

    public void ganarPuntos(int puntos) {
        this.puntuacion += puntos;
    }

    public int getPuntuacion() {
        return puntuacion;
    }
}