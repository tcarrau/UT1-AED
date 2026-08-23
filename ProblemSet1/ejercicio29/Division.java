package ucu.edu.aed.ejercicio29;

/**
 * Divisiones de un jugador, de menor a mayor nivel.
 *
 * <p>El orden de declaración define el orden natural (ordinal): a mayor
 * ordinal, mayor división. Esto permite comparar divisiones directamente
 * con {@link Enum#compareTo(Enum)}.</p>
 */
public enum Division {
    BRONCE, PLATA, ORO, PLATINO, DIAMANTE
}
