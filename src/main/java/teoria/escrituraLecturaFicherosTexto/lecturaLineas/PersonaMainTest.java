package teoria.escrituraLecturaFicherosTexto.lecturaLineas;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PersonaMainTest {

    // === TEST PARA LA REFACTORIZACIÓN 11 (Constante DELIMITADOR_CSV) ===
    @Test
    void testConstanteDelimitadorCSV() {
        // Comprobamos que la constante existe en Main y no está vacía
        assertNotNull(Main.DELIMITADOR_CSV, "La constante DELIMITADOR_CSV debería estar definida.");
        assertEquals(",", Main.DELIMITADOR_CSV, "La constante debe ser una coma.");

        // Simulamos el comportamiento del split usando la constante refactorizada
        String lineaPrueba = "Elena Nito,45";
        String[] tokens = lineaPrueba.split(Main.DELIMITADOR_CSV);

        // Verificamos que el split funciona correctamente usando la constante
        assertEquals(2, tokens.length, "La línea debería dividirse en 2 partes.");
        assertEquals("Elena Nito", tokens[0].trim());
        assertEquals("45", tokens[1].trim());
    }

    // === TEST PARA LA REFACTORIZACIÓN 12 (Inline de la Ruta del Archivo) ===
    @Test
    void testRutaArchivoInlineExisteYEsLegible() {
        // Definimos la ruta tal y como quedó fija en el Inline dentro de Files.readAllLines
        Path rutaInline = Paths.get("ficheros/personas.csv");

        // Verificamos que el archivo existe físicamente donde el Inline apunta
        assertTrue(Files.exists(rutaInline), "El archivo 'personas.csv' no existe en la ruta del Inline.");

        // Verificamos que el sistema puede leerlo sin lanzar excepciones de acceso
        assertTrue(Files.isReadable(rutaInline), "El archivo en la ruta del Inline no tiene permisos de lectura.");
    }



}