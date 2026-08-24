package ucu.edu.aed.ejercicio29;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import ucu.edu.aed.tda.TDALista;
import ucu.edu.implementaciones.ListaArray;

// Requiere JUnit 5 (org.junit.jupiter) en el classpath.
class GestorConvocatoriaTest {

    private Jugador jugador(String nombre, Division division, int partidas,
                             EstadoJugador estado, int orden) {
        return new Jugador(nombre, division, partidas, estado, orden);
    }

    @Test
    void masDe20HabilitadosSoloEntranLos20DeMejorPrioridad() {
        TDALista<Jugador> jugadores = new ListaArray<>();
        for (int i = 0; i < 25; i++) {
            jugadores.agregar(jugador("J" + i, Division.ORO, i, EstadoJugador.HABILITADO, i));
        }

        ResultadoConvocatoria resultado = new GestorConvocatoria().armarConvocatoria(jugadores);

        assertEquals(20, resultado.getTitulares().tamaño());
        assertEquals(5, resultado.getSuplentes().tamaño());
        assertEquals(0, resultado.getConvocadosPendientes().tamaño());
        assertEquals(0, resultado.getDeficit());
        assertEquals("J0", resultado.getTitulares().obtener(0).getNombre());
        assertEquals("J19", resultado.getTitulares().obtener(19).getNombre());
    }

    @Test
    void mayorDivisionEsPrioritariaSobreMenosPartidasJugadas() {
        TDALista<Jugador> jugadores = new ListaArray<>();
        jugadores.agregar(jugador("Bronce, pocas partidas", Division.BRONCE, 1, EstadoJugador.HABILITADO, 0));
        jugadores.agregar(jugador("Diamante, muchas partidas", Division.DIAMANTE, 999, EstadoJugador.HABILITADO, 1));

        ResultadoConvocatoria resultado = new GestorConvocatoria().armarConvocatoria(jugadores);

        assertEquals("Diamante, muchas partidas", resultado.getTitulares().obtener(0).getNombre());
        assertEquals("Bronce, pocas partidas", resultado.getTitulares().obtener(1).getNombre());
    }

    @Test
    void empateEnDivisionYPartidasLoDesempataElOrdenDeRegistro() {
        TDALista<Jugador> jugadores = new ListaArray<>();
        jugadores.agregar(jugador("Segundo en registrarse", Division.ORO, 10, EstadoJugador.HABILITADO, 5));
        jugadores.agregar(jugador("Primero en registrarse", Division.ORO, 10, EstadoJugador.HABILITADO, 2));

        ResultadoConvocatoria resultado = new GestorConvocatoria().armarConvocatoria(jugadores);

        assertEquals("Primero en registrarse", resultado.getTitulares().obtener(0).getNombre());
    }

    @Test
    void completaConLesionadosOSuspendidosDeMejorDivisionSiFaltanHabilitados() {
        TDALista<Jugador> jugadores = new ListaArray<>();
        for (int i = 0; i < 15; i++) {
            jugadores.agregar(jugador("Titular" + i, Division.PLATA, i, EstadoJugador.HABILITADO, i));
        }
        jugadores.agregar(jugador("Lesionado Diamante", Division.DIAMANTE, 0, EstadoJugador.LESIONADO, 100));
        jugadores.agregar(jugador("Suspendido Bronce", Division.BRONCE, 0, EstadoJugador.SUSPENDIDO, 101));

        ResultadoConvocatoria resultado = new GestorConvocatoria().armarConvocatoria(jugadores);

        assertEquals(15, resultado.getTitulares().tamaño());
        assertEquals(2, resultado.getConvocadosPendientes().tamaño());
        assertEquals("Lesionado Diamante", resultado.getConvocadosPendientes().obtener(0).getNombre());
        assertEquals(3, resultado.getDeficit()); // 15 titulares + 2 pendientes = 17, faltan 3
    }

    @Test
    void siNoAlcanzanJugadoresInformaElDeficitSinLanzarExcepcion() {
        TDALista<Jugador> jugadores = new ListaArray<>();
        jugadores.agregar(jugador("Único", Division.ORO, 3, EstadoJugador.HABILITADO, 0));

        ResultadoConvocatoria resultado = new GestorConvocatoria().armarConvocatoria(jugadores);

        assertEquals(1, resultado.getTitulares().tamaño());
        assertTrue(resultado.hayDeficit());
        assertEquals(19, resultado.getDeficit());
    }

    @Test
    void catalogoVacioNoLanzaExcepcionYReportaDeficitTotal() {
        TDALista<Jugador> jugadores = new ListaArray<>();

        ResultadoConvocatoria resultado = new GestorConvocatoria().armarConvocatoria(jugadores);

        assertEquals(0, resultado.getTitulares().tamaño());
        assertEquals(20, resultado.getDeficit());
    }
}
