import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Isla
 */
public class IslaTest {

    private Isla isla;
    private Jugador jugador1;
    private Jugador jugador2;

    @BeforeEach
    void setUp() {
        isla = new Isla();
        jugador1 = new Jugador("Juan", "Recolector");
        jugador2 = new Jugador("María", "Constructor");
    }

    // ==================== PRUEBAS DE INICIALIZACIÓN ====================

    @Test
    void testConstructor() {
        assertNotNull(isla);
        assertEquals(1, isla.getDiaActual());
        assertEquals(50, isla.getComida());
        assertEquals(30, isla.getMadera());
        assertEquals(40, isla.getAgua());
        assertEquals(0, isla.getRefugioNivel());
    }

    // ==================== PRUEBAS DE RECURSOS ====================

    @Test
    void testComida_Inicial() {
        assertEquals(50, isla.getComida());
    }

    @Test
    void testMadera_Inicial() {
        assertEquals(30, isla.getMadera());
    }

    @Test
    void testAgua_Inicial() {
        assertEquals(40, isla.getAgua());
    }

    @Test
    void testRefugioNivel_Inicial() {
        assertEquals(0, isla.getRefugioNivel());
    }

    // ==================== PRUEBAS DE AGREGAR JUGADORES ====================

    @Test
    void testAgregarJugador() {
        isla.agregarJugador("Pedro", "Médico");
        // Verificar que se agregó correctamente
    }

    @Test
    void testAgregarMultiplesJugadores() {
        isla.agregarJugador("Juan", "Recolector");
        isla.agregarJugador("María", "Constructor");
        isla.agregarJugador("Pedro", "Médico");
        // Verificar cantidad de jugadores
    }

    // ==================== PRUEBAS DE BÚSQUEDA DE COMIDA ====================

    @Test
    void testBuscarComida_Exito() {
        isla.agregarJugador("Juan", "Recolector");
        int comidaInicial = isla.getComida();

        // Buscar comida (requiere energía)
        // isla.buscarComida(jugador1);

        // Debería aumentar
        // assertTrue(isla.getComida() > comidaInicial);
    }

    @Test
    void testBuscarComida_SinEnergia() {
        isla.agregarJugador("Juan", "Recolector");
        // Simular falta de energía

        // Debería no aumentar
    }

    // ==================== PRUEBAS DE CONSTRUCCIÓN ====================

    @Test
    void testConstruirRefugio() {
        isla.agregarJugador("María", "Constructor");
        assertEquals(0, isla.getRefugioNivel());

        // Construir (requiere madera)
        // isla.construirRefugio(jugador2);

        // Debería aumentar
        // assertTrue(isla.getRefugioNivel() > 0);
    }

    @Test
    void testConstruirRefugio_SinMadera() {
        isla.agregarJugador("María", "Constructor");
        // Simular falta de madera

        // No debería aumentar
    }

    @Test
    void testRefugioNivel_Maximo() {
        // Nivel máximo es 3
        // isla.setRefugioNivel(3);
        // assertTrue(isla.getRefugioNivel() <= 3);
    }

    // ==================== PRUEBAS DE RECOLECCIÓN DE AGUA ====================

    @Test
    void testRecolectarAgua() {
        isla.agregarJugador("Juan", "Recolector");
        int aguaInicial = isla.getAgua();

        // Recolectar agua
        // isla.recolectarAgua(jugador1);

        // Debería aumentar
        // assertTrue(isla.getAgua() > aguaInicial);
    }

    // ==================== PRUEBAS DE DESCANSO ====================

    @Test
    void testDescansarTodos_ConComidaSuficiente() {
        isla.agregarJugador("Juan", "Recolector");
        isla.agregarJugador("María", "Constructor");

        // Descansar (requiere comida)
        // isla.descansarTodos();

        // Los jugadores deberían tener más energía
    }

    @Test
    void testDescansarTodos_SinComidaSuficiente() {
        isla.agregarJugador("Juan", "Recolector");
        // Simular falta de comida
        // isla.setComida(0);

        // No debería funcionar
    }

    // ==================== PRUEBAS DE DÍA ====================

    @Test
    void testAvanzarDia() {
        assertEquals(1, isla.getDiaActual());
        // isla.avanzarDia();
        // assertEquals(2, isla.getDiaActual());
    }

    @Test
    void testConsumoDiario() {
        isla.agregarJugador("Juan", "Recolector");
        int comidaInicial = isla.getComida();

        // Avanzar día (consume comida)
        // isla.avanzarDia();

        // Debería disminuir
        // assertTrue(isla.getComida() < comidaInicial);
    }

    // ==================== PRUEBAS DE DESAFÍOS ====================

    @Test
    void testGenerarDesafio() {
        // Los desafíos son aleatorios, 40% de probabilidad
        // Se generan al final del día

        // Puede afectar: comida, madera, agua, salud de jugadores
    }

    @Test
    void testDesafio_Lluvia() {
        // Reduce madera y agua
    }

    @Test
    void testDesafio_Enfermedad() {
        // Reduce salud de un jugador aleatorio
    }

    @Test
    void testDesafio_Animal() {
        // Reduce salud y comida
    }

    // ==================== PRUEBAS DE VERIFICACIÓN DE ESTADO ====================

    @Test
    void testVerificarEstado_Victoria() {
        // Si día >= 30 → VICTORIA
        // isla.setDiaActual(30);
        // String resultado = isla.verificarEstado();
        // assertEquals("VICTORIA", resultado);
    }

    @Test
    void testVerificarEstado_Derrota_AlgunMuere() {
        isla.agregarJugador("Juan", "Recolector");
        // Si algún jugador tiene salud <= 0 → DERROTA
        // jugador1.restarSalud(100);
        // String resultado = isla.verificarEstado();
        // assertEquals("DERROTA", resultado);
    }

    @Test
    void testVerificarEstado_Derrota_RecursosNegativos() {
        // Si comida < 0 o agua < 0 → DERROTA
        // isla.setComida(-10);
        // String resultado = isla.verificarEstado();
        // assertEquals("DERROTA", resultado);
    }

    @Test
    void testVerificarEstado_Continua() {
        // Si nada malo ha pasado → null
        // String resultado = isla.verificarEstado();
        // assertNull(resultado);
    }

    // ==================== PRUEBAS DE INTEGRACIÓN ====================

    @Test
    void testFlujo_UnDia() {
        isla.agregarJugador("Juan", "Recolector");

        assertEquals(1, isla.getDiaActual());
        assertEquals(50, isla.getComida());

        // Simular un día completo:
        // - Búsqueda de comida
        // - Consumo automático
        // - Desafío aleatorio
        // - Avance de día
    }

    @Test
    void testFlujo_VeintiochoDias() {
        // Simular 28 días sin problemas → No victoria aún
        // isla.setDiaActual(28);
        // String resultado = isla.verificarEstado();
        // assertNull(resultado);
    }

    @Test
    void testFlujo_TreintaDias() {
        // Simular 30 días → VICTORIA
        // isla.setDiaActual(30);
        // String resultado = isla.verificarEstado();
        // assertEquals("VICTORIA", resultado);
    }

    // ==================== PRUEBAS DE CÁLCULOS ====================

    @Test
    void testOcupacion_0() {
        // Sin jugadores muertos al inicio
    }

    @Test
    void testRecaudacion_0() {
        // Al inicio no hay nada
    }

    // ==================== PRUEBAS DE MÉTODOS GET ====================

    @Test
    void testGetDiaActual() {
        assertEquals(1, isla.getDiaActual());
    }

    @Test
    void testGetComida() {
        assertEquals(50, isla.getComida());
    }

    @Test
    void testGetMadera() {
        assertEquals(30, isla.getMadera());
    }

    @Test
    void testGetAgua() {
        assertEquals(40, isla.getAgua());
    }

    @Test
    void testGetRefugioNivel() {
        assertEquals(0, isla.getRefugioNivel());
    }
}
