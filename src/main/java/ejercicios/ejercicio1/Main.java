package ejercicios.ejercicio1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static final String PAIS_ESPANA = "spain";
    public static final String PAIS_CHINA = "china";
    public static final int POS_LONG = 2;
    public static final int POS_LAT = 3;

    public static void main(String[] args) {
        Path inPath  = Paths.get("ficheros/ciudades.csv");
        Path outPath = Paths.get("ficheros/ciudadesAnalisis.txt");
        Set<Ciudad> ciudades = new HashSet<>();
        //lectura del fichero csv
        cargarCiudadesDesdeCSV(inPath, ciudades);
        System.out.printf("Leídas %d ciudades%n", ciudades.size());
        System.out.println(obtenerDatos(ciudades, 0));
        try {
            Files.writeString(outPath, obtenerDatos(ciudades, 0));
            System.out.printf("Escritos %d bytes en el fichero %s%n", Files.size(outPath), outPath);
        } catch (IOException e) {
            System.err.println(e);
        }
    }

    private static void cargarCiudadesDesdeCSV(Path inPath, Set<Ciudad> ciudades) {
        try {
            List<String> lineas = Files.readAllLines(inPath);
            for (String linea : lineas) {
                String[] tokens = linea.split(",");
                try {
                    crearYAnadirCiudad(ciudades, tokens);
                } catch (NumberFormatException e) {
                    System.err.println(e);                }
            }
        } catch (IOException e) {
            System.err.println(e);;
        }
    }

    private static void crearYAnadirCiudad(Set<Ciudad> ciudades, String[] tokens) {
        double longitud = Double.parseDouble(tokens[POS_LONG]);
        double latitud = Double.parseDouble(tokens[POS_LAT]);
        String nombre = tokens[0];
        String pais = tokens[1];
        ciudades.add(new Ciudad(nombre, pais, longitud, latitud ));
    }

    static String obtenerDatos(Set<Ciudad> ciudades, double latitudReferencia) {
        long nCiudadesNorte = ciudades.stream().
                                filter(ciudad -> ciudad.getLatitud() > latitudReferencia).
                                count();
        long nCiudadesEste = ciudades.stream().
                filter(ciudad -> ciudad.getLongitud() > latitudReferencia).
                count();
        long nCiudadesSpain = ciudades.stream().
                filter(ciudad -> ciudad.getNombrePais().equalsIgnoreCase(PAIS_ESPANA)).
                count();
        long nCiudadesChina = ciudades.stream().
                filter(ciudad -> ciudad.getNombrePais().equalsIgnoreCase(PAIS_CHINA)).
                count();
        return formatearSalida(ciudades, nCiudadesNorte, nCiudadesEste, nCiudadesSpain, nCiudadesChina);
    }

    private static String formatearSalida(Set<Ciudad> ciudades, long nCiudadesNorte, long nCiudadesEste, long nCiudadesSpain, long nCiudadesChina) {
        StringBuilder sBuilder = new StringBuilder();
        sBuilder.append("Nº de ciudades del norte: ").append(nCiudadesNorte).append('\n');
        int size = ciudades.size();
        sBuilder.append("Nº de ciudades del sur: ").
                append(
                        size - nCiudadesNorte).append('\n');
        sBuilder.append("Nº de ciudades del este: ").append(nCiudadesEste).append('\n');
        sBuilder.append("Nº de ciudades del oeste: ").
                append(size - nCiudadesEste).append('\n');
        sBuilder.append("Nº de ciudades de españa: ").append(nCiudadesSpain).append('\n');
        sBuilder.append("Nº de ciudades de china: ").append(nCiudadesChina);

        return sBuilder.toString();
    }
}
