/**
 * Representa un asteroide o nave enemiga con IA básica.
 * Hereda de EntidadVideojuego.
 */
public class Enemigo extends EntidadVideojuego {
    private String estadoIA;

    private static final int ANCHO_ENEMIGO = 2;
    private static final int ALTO_ENEMIGO = 2;
    private static final int ENERGIA_ENEMIGO = 30;
    
    // Constantes para evitar Magic Strings
    public static final String ESTADO_PATRULLA = "PATRULLAR";
    public static final String ESTADO_PERSEGUIR = "PERSEGUIR";
    
    // Rango de visión (Constante en lugar de Magic Number)
    private static final int RANGO_VISION = 5;

    public Enemigo(int x, int y, String nombre) {
        super(x, y, ANCHO_ENEMIGO, ALTO_ENEMIGO, nombre, ENERGIA_ENEMIGO);
        this.estadoIA = ESTADO_PATRULLA;
    }

    @Override
    public void actualizar() {
        // En esta versión base no hacemos nada sin el jugador, 
        // usaremos el método sobrecargado evaluarComportamiento.
    }

    /**
     * FUNCIONALIDAD AVANZADA 2: Comportamiento básico NPC.
     * Cambia de estado según la distancia al jugador.
     */
    public void evaluarComportamiento(Jugador jugador) {
        if (jugador == null || !jugador.estaVivo()) return;

        // Cálculo de distancia matemática simple (sin raíz cuadrada para optimizar en enteros)
        int distanciaX = Math.abs(this.x - jugador.getX());
        int distanciaY = Math.abs(this.y - jugador.getY());
        
        // Si el jugador entra en su rango, cambia a PERSEGUIR
        if (distanciaX <= RANGO_VISION && distanciaY <= RANGO_VISION) {
            this.estadoIA = ESTADO_PERSEGUIR;
            System.out.println("[IA] " + nombre + " ha detectado al jugador! Cambiando a estado: " + estadoIA);
            
            // Lógica simple de persecución: se mueve 1 casilla hacia el jugador
            if (this.x < jugador.getX()) this.x++;
            else if (this.x > jugador.getX()) this.x--;
            
            if (this.y < jugador.getY()) this.y++;
            else if (this.y > jugador.getY()) this.y--;
            
        } else {
            this.estadoIA = ESTADO_PATRULLA;
        }
    }

    public String getEstadoIA() {
        return estadoIA;
    }
}