package ejercicios.ejercicio1;

import java.util.Objects;

public class Ciudad {
    private final String nombreCiudad;
    private final String nombrePais;
    private final double longitud;
    private final double latitud;

    public Ciudad(String nombreCiudad, String nombrePais, double longitud, double latitud) {
        this.nombreCiudad = nombreCiudad;
        this.nombrePais = nombrePais;
        this.longitud = longitud;
        this.latitud = latitud;
    }

    public String getNombreCiudad() {
        return nombreCiudad;
    }

    public String getNombrePais() {
        return nombrePais;
    }

    public double getLongitud() {
        return longitud;
    }

    public double getLatitud() {
        return latitud;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Ciudad ciudad = (Ciudad) o;
        return Objects.equals(getNombreCiudad().toLowerCase(), ciudad.getNombreCiudad().toLowerCase())
                && Objects.equals(getNombrePais().toLowerCase(), ciudad.getNombrePais().toLowerCase());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getNombreCiudad(), getNombrePais());
    }

    @Override
    public String toString() {
        StringBuilder sBuilder = new StringBuilder();
        sBuilder.append("ciudad: ").append(getNombreCiudad()).append('\n');
        sBuilder.append("país: ").append(getNombrePais()).append('\n');
        sBuilder.append("latitud: ").append(String.format("%.2f", getLatitud())).append('\n');
        sBuilder.append("longitud: ").append(String.format("%.2f", getLongitud())).append('\n');
        return sBuilder.toString();
    }






}
