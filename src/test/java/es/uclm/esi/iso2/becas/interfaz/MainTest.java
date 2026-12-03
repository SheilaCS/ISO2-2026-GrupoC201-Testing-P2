package es.uclm.esi.iso2.becas.interfaz;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMain() {

        // Guardamos la entrada y salida originales
        InputStream entradaOriginal = System.in;
        PrintStream salidaOriginal = System.out;

        // Simulamos los datos de un estudiante válido
        String datos = "9\n25000\n10\n0\n0\nn\n";

        ByteArrayInputStream entrada =
            new ByteArrayInputStream(
                datos.getBytes(StandardCharsets.UTF_8)
            );

        ByteArrayOutputStream salida =
            new ByteArrayOutputStream();

        try {

            // Sustituimos la entrada y salida de la consola
            System.setIn(entrada);
            System.setOut(new PrintStream(
                salida, true, StandardCharsets.UTF_8
            ));

            // Ejecutamos el método main
            Main.main(new String[0]);

            // Comprobamos los resultados
            String resultado =
                salida.toString(StandardCharsets.UTF_8);

            assertTrue(
                resultado.contains("Beca de Excelencia")
            );

            assertTrue(
                resultado.contains("Hasta pronto.")
            );

        } finally {

            // Restauramos la entrada y salida originales
            System.setIn(entradaOriginal);
            System.setOut(salidaOriginal);
        }
    }
    // Prueba del constructor de Main
    @Test
    void testConstructorMain() {

        assertNotNull(new Main());
    }
}