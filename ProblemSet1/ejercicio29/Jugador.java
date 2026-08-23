package ucu.edu.aed.ejercicio29;

import java.util.Objects;

/**
 * Jugador registrado en la plataforma.
 *
 * <p>Implementa {@link Comparable} aplicando el criterio de prioridad de
 * convocatoria: mayor división primero; ante empate, menor cantidad de
 * partidas jugadas; ante empate persistente, quien se registró primero.
 * Concentrar el criterio acá evita repetirlo (o desalinearlo) en cada lugar
 * que necesite ordenar jugadores.</p>
 */
public class Jugador implements Comparable<Jugador> {
    private final String nombre;
    private final Division division;
    private final int partidasJugadas;
    private final EstadoJugador estado;
    private final int ordenRegistro; // 0 = primer jugador registrado en la plataforma

    public Jugador(String nombre, Division division, int partidasJugadas,
                    EstadoJugador estado, int ordenRegistro) {
        this.nombre = Objects.requireNonNull(nombre, "El nombre no puede ser null");
        this.division = Objects.requireNonNull(division, "La división no puede ser null");
        if (partidasJugadas < 0) {
            throw new IllegalArgumentException("Las partidas jugadas no pueden ser negativas");
        }
        this.partidasJugadas = partidasJugadas;
        this.estado = Objects.requireNonNull(estado, "El estado no puede ser null");
        this.ordenRegistro = ordenRegistro;
    }

    public String getNombre() {
        return nombre;
    }

    public Division getDivision() {
        return division;
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    public EstadoJugador getEstado() {
        return estado;
    }

    public int getOrdenRegistro() {
        return ordenRegistro;
    }

    public boolean estaHabilitado() {
        return estado == EstadoJugador.HABILITADO;
    }

    @Override
    public int compareTo(Jugador otro) {
        int porDivision = otro.division.compareTo(this.division); // mayor división primero
        if (porDivision != 0) {
            return porDivision;
        }
        int porPartidas = Integer.compare(this.partidasJugadas, otro.partidasJugadas); // menos partidas primero
        if (porPartidas != 0) {
            return porPartidas;
        }
        return Integer.compare(this.ordenRegistro, otro.ordenRegistro); // registrado antes, primero
    }

    @Override
    public String toString() {
        return nombre + " [" + division + ", " + partidasJugadas + " pj, " + estado + "]";
    }
}
