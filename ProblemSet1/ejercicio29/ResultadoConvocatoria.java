package ucu.edu.aed.ejercicio29;

import ucu.edu.aed.tda.TDALista;

/**
 * Resultado de armar la convocatoria: titulares, suplentes, los convocados
 * pendientes (lesionados/suspendidos citados para cubrir cupos) y el déficit
 * de cupos que no se llegó a cubrir, si lo hay.
 */
public class ResultadoConvocatoria {
    public static final int CUPOS_TITULARES = 20;

    private final TDALista<Jugador> titulares;
    private final TDALista<Jugador> suplentes;
    private final TDALista<Jugador> convocadosPendientes;
    private final int deficit;

    public ResultadoConvocatoria(TDALista<Jugador> titulares, TDALista<Jugador> suplentes,
                                  TDALista<Jugador> convocadosPendientes) {
        this.titulares = titulares;
        this.suplentes = suplentes;
        this.convocadosPendientes = convocadosPendientes;

        int totalConvocados = titulares.tamaño() + convocadosPendientes.tamaño();
        this.deficit = Math.max(0, CUPOS_TITULARES - totalConvocados);
    }

    public TDALista<Jugador> getTitulares() {
        return titulares;
    }

    public TDALista<Jugador> getSuplentes() {
        return suplentes;
    }

    public TDALista<Jugador> getConvocadosPendientes() {
        return convocadosPendientes;
    }

    /** Cupos de titular que no se llegaron a cubrir. 0 si se completaron los 20. */
    public int getDeficit() {
        return deficit;
    }

    public boolean hayDeficit() {
        return deficit > 0;
    }
}
