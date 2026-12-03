package es.uclm.esi.iso2.becas.dominio;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

class PairwiseTest {

    private final GestorBecas gestor = new GestorBecas();

    // Casos de prueba Pairwise
    @ParameterizedTest(name = "{0}")
    @CsvFileSource(
        resources = "/casos_pairwise.csv",
        numLinesToSkip = 1
    )
    void testPairwise(String caso,
                      double nota,
                      String renta,
                      double distancia,
                      int discapacidad,
                      int hermanos,
                      String esperado) {

        BigDecimal rentaFamiliar;

        // Comprobar si la renta es nula
        if ("null".equals(renta)) {
            rentaFamiliar = null;
        } else {
            rentaFamiliar = new BigDecimal(renta);
        }

        // Casos con datos no válidos
        if (esperado.equals("EXCEPCION")) {

            assertThrows(
                DatosEstudianteInvalidosException.class,
                () -> {
                    Estudiante estudiante = new Estudiante(
                        nota,
                        rentaFamiliar,
                        distancia,
                        discapacidad,
                        hermanos
                    );

                    gestor.determinarBeca(estudiante);
                }
            );

        } else {

            // Casos con datos válidos
            Estudiante estudiante = new Estudiante(
                nota,
                rentaFamiliar,
                distancia,
                discapacidad,
                hermanos
            );

            TipoBeca resultado = gestor.determinarBeca(estudiante);

            assertEquals(
                TipoBeca.valueOf(esperado),
                resultado
            );
        }
    }

    // Caso adicional: estudiante nulo
    @Test
    void testEstudianteNulo() {

        assertThrows(
            DatosEstudianteInvalidosException.class,
            () -> gestor.determinarBeca(null)
        );
    }
}