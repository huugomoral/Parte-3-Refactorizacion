package ejercicios.ejercicio1;

import org.junit.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.assertTrue;

public class CiudadMainTest {

    @Test
    public void testObtenerDatos() {
        Set<Ciudad> ciudades = new HashSet<>();
        // Añadimos datos controlados para probar todos los filtros de obtenerDatos
        ciudades.add(new Ciudad("Madrid", "Spain", -3.70, 40.41));    // Norte, Oeste, España
        ciudades.add(new Ciudad("Barcelona", "Spain", 2.17, 41.38)); // Norte, Este, España
        ciudades.add(new Ciudad("Pekín", "China", 116.40, 39.90));   // Norte, Este, China
        ciudades.add(new Ciudad("Sídney", "Australia", 151.20, -33.86)); // Sur, Este, Otro

        String resultado = Main.obtenerDatos(ciudades, 0);

        // Verificaciones mediante assertions
        assertTrue(resultado.contains("Nº de ciudades del norte: 3"));
        assertTrue(resultado.contains("Nº de ciudades del sur: 1"));
        assertTrue(resultado.contains("Nº de ciudades del este: 3"));
        assertTrue(resultado.contains("Nº de ciudades del oeste: 1"));
        assertTrue(resultado.contains("Nº de ciudades de españa: 2"));
        assertTrue(resultado.contains("Nº de ciudades de china: 1"));
    }
}