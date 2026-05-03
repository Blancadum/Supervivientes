import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Jugador
 */
public class JugadorTest {

    private Jugador jugador;

    @BeforeEach
    void setUp() {
        jugador = new Jugador("Juan", "Recolector");
    }

    // ==================== PRUEBAS DE INICIALIZACIÓN ====================

    @Test
    void testConstructor() {
        assertEquals("Juan", jugador.getNombre());
        assertEquals("Recolector", jugador.getEspecialidad());
        assertEquals(100, jugador.getSalud());
        assertEquals(100, jugador.getEnergia());
    }

    @Test
    void testSalud_Inicial() {
        assertEquals(100, jugador.getSalud());
    }

    @Test
    void testEnergia_Inicial() {
        assertEquals(100, jugador.getEnergia());
    }

    // ==================== PRUEBAS DE GETTERS ====================

    @Test
    void testGetNombre() {
        assertEquals("Juan", jugador.getNombre());
    }

    @Test
    void testGetEspecialidad() {
        assertEquals("Recolector", jugador.getEspecialidad());
    }

    @Test
    void testGetSalud() {
        assertEquals(100, jugador.getSalud());
    }

    @Test
    void testGetEnergia() {
        assertEquals(100, jugador.getEnergia());
    }

    // ==================== PRUEBAS DE ESPECIALIDADES ====================

    @Test
    void testEspecialidad_Recolector() {
        Jugador j = new Jugador("Ana", "Recolector");
        assertEquals("Recolector", j.getEspecialidad());
    }

    @Test
    void testEspecialidad_Constructor() {
        Jugador j = new Jugador("Pedro", "Constructor");
        assertEquals("Constructor", j.getEspecialidad());
    }

    @Test
    void testEspecialidad_Medico() {
        Jugador j = new Jugador("Carlos", "Médico");
        assertEquals("Médico", j.getEspecialidad());
    }

    @Test
    void testEspecialidad_Cazador() {
        Jugador j = new Jugador("Miguel", "Cazador");
        assertEquals("Cazador", j.getEspecialidad());
    }

    // ==================== PRUEBAS DE ENERGÍA ====================

    @Test
    void testRestarEnergia() {
        jugador.restarEnergia(20);
        assertEquals(80, jugador.getEnergia());
    }

    @Test
    void testRestarEnergia_Multiple() {
        jugador.restarEnergia(20);
        jugador.restarEnergia(30);
        assertEquals(50, jugador.getEnergia());
    }

    @Test
    void testRestarEnergia_AlCero() {
        jugador.restarEnergia(100);
        assertEquals(0, jugador.getEnergia());
    }

    @Test
    void testRecuperarEnergia() {
        jugador.restarEnergia(30);
        jugador.recuperarEnergia(20);
        assertEquals(90, jugador.getEnergia());
    }

    @Test
    void testRecuperarEnergia_NoExcedeMax() {
        jugador.recuperarEnergia(50);
        assertEquals(100, jugador.getEnergia());
    }

    // ==================== PRUEBAS DE SALUD ====================

    @Test
    void testRestarSalud() {
        jugador.restarSalud(10);
        assertEquals(90, jugador.getSalud());
    }

    @Test
    void testRestarSalud_Multiple() {
        jugador.restarSalud(10);
        jugador.restarSalud(15);
        assertEquals(75, jugador.getSalud());
    }

    @Test
    void testRestarSalud_AlCero() {
        jugador.restarSalud(100);
        assertEquals(0, jugador.getSalud());
    }

    @Test
    void testComer() {
        jugador.restarSalud(30);
        jugador.comer(20);
        assertEquals(90, jugador.getSalud());
    }

    @Test
    void testComer_NoExcedeMax() {
        jugador.comer(50);
        assertEquals(100, jugador.getSalud());
    }

    // ==================== PRUEBAS DE ESTADO ====================

    @Test
    void testEstaVivo_Inicial() {
        assertTrue(jugador.estaVivo());
    }

    @Test
    void testEstaVivo_ConSaludBaja() {
        jugador.restarSalud(50);
        assertTrue(jugador.estaVivo());
    }

    @Test
    void testEstaVivo_ConSaludCero() {
        jugador.restarSalud(100);
        assertFalse(jugador.estaVivo());
    }

    @Test
    void testEstaVivo_ConSaludNegativa() {
        jugador.restarSalud(150);
        assertFalse(jugador.estaVivo());
    }

    // ==================== PRUEBAS DE INFORMACIÓN ====================

    @Test
    void testGetInfo() {
        String info = jugador.getInfo();
        assertNotNull(info);
        assertTrue(info.contains("Juan"));
        assertTrue(info.contains("100"));  // Salud inicial
    }

    @Test
    void testGetInfo_ConCambios() {
        jugador.restarSalud(25);
        jugador.restarEnergia(50);
        String info = jugador.getInfo();
        assertTrue(info.contains("75"));   // Salud
        assertTrue(info.contains("50"));   // Energía
    }

    // ==================== PRUEBAS DE INTEGRACIÓN ====================

    @Test
    void testFlujo_BuscarComida() {
        // Simular búsqueda de comida (resta energía)
        jugador.restarEnergia(20);
        assertEquals(80, jugador.getEnergia());
        assertTrue(jugador.estaVivo());
    }

    @Test
    void testFlujo_Enfermedad() {
        // Simular enfermedad (resta salud)
        jugador.restarSalud(15);
        assertEquals(85, jugador.getSalud());
        assertTrue(jugador.estaVivo());
    }

    @Test
    void testFlujo_ComerYDescansar() {
        // Día completo
        jugador.restarEnergia(50);
        jugador.restarSalud(10);

        jugador.recuperarEnergia(30);
        jugador.comer(15);

        assertEquals(100, jugador.getEnergia());  // Max después de recuperar
        assertEquals(100, jugador.getSalud());    // Max después de comer
    }

    @Test
    void testFlujo_DesdeCanadoHastaRecuperado() {
        // Inicio cansado y débil
        jugador.restarEnergia(60);
        jugador.restarSalud(40);

        assertEquals(40, jugador.getEnergia());
        assertEquals(60, jugador.getSalud());

        // Recuperación
        jugador.recuperarEnergia(40);
        jugador.comer(40);

        assertEquals(80, jugador.getEnergia());
        assertEquals(100, jugador.getSalud());
    }

    // ==================== PRUEBAS DE LÍMITES ====================

    @Test
    void testEnergiaNo_NegativaNiMayorA100() {
        // Energía no debe ser negativa
        jugador.restarEnergia(200);
        assertTrue(jugador.getEnergia() >= 0);

        // Energía no debe exceder 100
        jugador.recuperarEnergia(500);
        assertTrue(jugador.getEnergia() <= 100);
    }

    @Test
    void testSaludNo_MayorA100() {
        jugador.comer(500);
        assertTrue(jugador.getSalud() <= 100);
    }
}
