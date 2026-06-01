/**
 * Clase base abstracta para todos los elementos del juego.
 * Cumple con la restricción de arquitectura y proporciona la lógica matemática de colisión.
 */
public abstract class EntidadVideojuego {
    // Encapsulación: protected para que las clases hijas (Jugador, Enemigo) puedan acceder
    protected int x;
    protected int y;
    protected int ancho;
    protected int alto;
    protected String nombre;
    protected int energia;

    // Constructor sin "magic numbers", todo se inicializa por parámetro
    public EntidadVideojuego(int x, int y, int ancho, int alto, String nombre, int energia) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.nombre = nombre;
        this.energia = energia;
    }

    /**
     * Método abstracto central. 
     * Cada entidad (Jugador o Enemigo) decidirá cómo moverse o actuar en el bucle.
     */
    public abstract void actualizar();

    /**
     * FUNCIONALIDAD AVANZADA 1: Detector de Colisiones Simple (AABB).
     * Verifica matemáticamente si los rectángulos de dos entidades se superponen.
     */
    public boolean colisionaCon(EntidadVideojuego otra) {
        return (this.x < otra.x + otra.ancho &&
                this.x + this.ancho > otra.x &&
                this.y < otra.y + otra.alto &&
                this.y + this.alto > otra.y);
    }

    // --- Lógica de estado y encapsulación (Getters / Setters) ---

    public void recibirDanio(int cantidad) {
        this.energia -= cantidad;
        if (this.energia < 0) {
            this.energia = 0; // Evitamos vidas negativas (Regla de negocio)
        }
    }

    public boolean estaVivo() {
        return this.energia > 0;
    }

    public String getNombre() { return nombre; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getEnergia() { return energia; }
}