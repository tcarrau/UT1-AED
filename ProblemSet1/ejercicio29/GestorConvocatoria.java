package ucu.edu.aed.ejercicio29;

import java.util.Comparator;
import ucu.edu.aed.tda.TDALista;
import ucu.edu.implementaciones.ListaArray;

/**
 * Gestiona el armado de la convocatoria a partir del catálogo de jugadores.
 *
 * <p>Usa {@link ListaArray} como implementación concreta de {@link TDALista}
 * para las estructuras auxiliares, la misma que se usó en el resto del
 * curso: {@code agregar} y {@code obtener(i)} son O(1), que es todo lo que
 * necesita el algoritmo.</p>
 */
public class GestorConvocatoria {

    public ResultadoConvocatoria armarConvocatoria(TDALista<Jugador> jugadores) {
        if (jugadores == null) {
            throw new IllegalArgumentException("La lista de jugadores no puede ser null");
        }

        // 1) Separar habilitados de lesionados/suspendidos en una única pasada.
        TDALista<Jugador> habilitados = new ListaArray<>();
        TDALista<Jugador> noHabilitados = new ListaArray<>();
        for (int i = 0; i < jugadores.tamaño(); i++) {
            Jugador jugador = jugadores.obtener(i);
            if (jugador.estaHabilitado()) {
                habilitados.agregar(jugador);
            } else {
                noHabilitados.agregar(jugador);
            }
        }

        // 2) Ordenar ambos grupos según el criterio de prioridad del jugador.
        TDALista<Jugador> habilitadosOrdenados = habilitados.ordenar(Comparator.naturalOrder());
        TDALista<Jugador> noHabilitadosOrdenados = noHabilitados.ordenar(Comparator.naturalOrder());

        // 3) Los primeros 20 habilitados por prioridad son titulares; el resto, suplentes.
        TDALista<Jugador> titulares = new ListaArray<>();
        TDALista<Jugador> suplentes = new ListaArray<>();
        for (int i = 0; i < habilitadosOrdenados.tamaño(); i++) {
            Jugador jugador = habilitadosOrdenados.obtener(i);
            if (titulares.tamaño() < ResultadoConvocatoria.CUPOS_TITULARES) {
                titulares.agregar(jugador);
            } else {
                suplentes.agregar(jugador);
            }
        }

        // 4) Si faltan cupos, completar con lesionados/suspendidos de mejor división.
        TDALista<Jugador> convocadosPendientes = new ListaArray<>();
        for (int i = 0; i < noHabilitadosOrdenados.tamaño()
                && titulares.tamaño() + convocadosPendientes.tamaño() < ResultadoConvocatoria.CUPOS_TITULARES;
                i++) {
            convocadosPendientes.agregar(noHabilitadosOrdenados.obtener(i));
        }

        // 5) El déficit, si lo hay, se informa dentro del resultado; no es un error.
        return new ResultadoConvocatoria(titulares, suplentes, convocadosPendientes);
    }
}
