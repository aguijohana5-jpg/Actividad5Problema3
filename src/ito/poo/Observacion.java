package ito.poo;

import java.util.Objects;

public class Observacion implements Comparable<Observacion> {

    private double latitud;
    private double longitud;
    private String periodo;
    private double distancia;
    private String tipoDistancia;

    public Observacion(double latitud, double longitud, String periodo, double distancia, String tipoDistancia) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.periodo = periodo;
        this.distancia = distancia;
        this.tipoDistancia = tipoDistancia;
    }

    // GETTERS Y SETTERS
    public double getLatitud() {
        return latitud;
    }

    public void setLatitud(double latitud) {
        this.latitud = latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public String getTipoDistancia() {
        return tipoDistancia;
    }

    public void setTipoDistancia(String tipoDistancia) {
        this.tipoDistancia = tipoDistancia;
    }

    // Comparable
    @Override
    public int compareTo(Observacion otra) {
        int cmp = this.periodo.compareToIgnoreCase(otra.periodo);
        if (cmp == 0) {
            cmp = Double.compare(this.distancia, otra.distancia);
        }
        return cmp;
    }

    // equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Observacion)) return false;
        Observacion otra = (Observacion) obj;
        return Double.compare(latitud, otra.latitud) == 0 &&
                Double.compare(longitud, otra.longitud) == 0 &&
                Double.compare(distancia, otra.distancia) == 0 &&
                Objects.equals(periodo.toLowerCase(), otra.periodo.toLowerCase()) &&
                Objects.equals(tipoDistancia.toLowerCase(), otra.tipoDistancia.toLowerCase());
    }

    // hashCode
    @Override
    public int hashCode() {
        return Objects.hash(latitud, longitud, distancia,
                periodo.toLowerCase(), tipoDistancia.toLowerCase());
    }

    // toString
    @Override
    public String toString() {
        return "Observacion{" +
                "latitud=" + latitud +
                ", longitud=" + longitud +
                ", periodo='" + periodo + '\'' +
                ", distancia=" + distancia +
                ", tipoDistancia='" + tipoDistancia + '\'' +
                '}';
    }
}