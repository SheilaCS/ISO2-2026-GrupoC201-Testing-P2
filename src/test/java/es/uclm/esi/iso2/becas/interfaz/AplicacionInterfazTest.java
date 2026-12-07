package es.uclm.esi.iso2.becas.interfaz;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

import es.uclm.esi.iso2.becas.dominio.GestorBecas;

import static org.junit.jupiter.api.Assertions.*;

class AplicacionInterfazTest {

    // Simula la entrada por teclado y recoge la salida
    private String ejecutarAplicacion(String datos) {

        ByteArrayInputStream entrada =
            new ByteArrayInputStream(
                datos.getBytes(StandardCharsets.UTF_8)
            );

        ByteArrayOutputStream salida =
            new ByteArrayOutputStream();

        LectorInterfaz lector = new LectorInterfaz(entrada);

        EscritorInterfaz escritor = new EscritorInterfaz(
            new PrintStream(salida, true, StandardCharsets.UTF_8)
        );

        GestorBecas gestor = new GestorBecas();

        AplicacionInterfaz aplicacion =
            new AplicacionInterfaz(lector, escritor, gestor);

        aplicacion.ejecutar();

        return salida.toString(StandardCharsets.UTF_8);
    }

    // I1: estudiante válido y finalizar
    @Test
    void testEstudianteValido() {

        String datos = "9\n25000\n10\n0\n0\nn\n";

        String resultado = ejecutarAplicacion(datos);

        assertTrue(resultado.contains("Beca de Excelencia"));
        assertTrue(resultado.contains("Hasta pronto."));
        assertFalse(resultado.contains("Error:"));
    }

    // I2: formatos incorrectos, repetir y estudiante inválido
    @Test
    void testDatosIncorrectos() {

        String datos =
            "abc\n" +
            "7,5\n" +
            "abc\n" +
            "17000\n" +
            "abc\n" +
            "120\n" +
            "abc\n" +
            "15\n" +
            "abc\n" +
            "1\n" +
            "quizá\n" +
            "s\n" +
            "11\n" +
            "17000\n" +
            "20\n" +
            "15\n" +
            "1\n" +
            "n\n";

        String resultado = ejecutarAplicacion(datos);

        assertTrue(resultado.contains("Introduce un número válido."));
        assertTrue(resultado.contains("Introduce un número entero válido."));
        assertTrue(resultado.contains("Responda s o n."));
        assertTrue(resultado.contains("Beca de Residencia"));
        assertTrue(resultado.contains("Error:"));
        assertTrue(resultado.contains("Hasta pronto."));
    }

    // I3: la entrada termina antes de completar los datos
    @Test
    void testFinDeEntrada() {

        String datos = "7.5\n17000\n";

        String resultado = ejecutarAplicacion(datos);

        assertTrue(resultado.contains("Fin de la entrada de datos."));
        assertTrue(resultado.contains("Hasta pronto."));
    }
}