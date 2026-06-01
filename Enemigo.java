/**
 * Representa un asteroide o nave enemiga. Hereda de EntidadVideojuego.
 */
public class Enemigo extends EntidadVideojuego {
    private String estadoIA;

    private static final int ANCHO_ENEMIGO = 2;
    private static final int ALTO_ENEMIGO = 2;
    private static final int ENERGIA_ENEMIGO = 30;
    
    // Constante para evitar Magic Strings en el comportamiento base
    public static final String ESTADO_PATRULLA = "PATRULLAR";

    public Enemigo(int x, int y, String nombre) {
        super(x, y, ANCHO_ENEMIGO, ALTO_ENEMIGO, nombre, ENERGIA_ENEMIGO);
        this.estadoIA = ESTADO_PATRULLA;
    }

    @Override
    public void actualizar() {
        // Comportamiento base por defecto en el core del motor
        System.out.println("[IA] Enemigo " + nombre + " en estado: " + estadoIA + " en (" + x + ", " + y + ")");
    }

    public String getEstadoIA() {
        return estadoIA;
    }

    public void setEstadoIA(String estadoIA) {
        this.estadoIA = estadoIA;
    }
}