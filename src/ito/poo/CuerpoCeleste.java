package ito.poo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CuerpoCeleste implements Comparable<CuerpoCeleste> {

    private String nombre;
    private String composicion;
    private List<Observacion> observaciones;

    // Constructor
    public CuerpoCeleste(String nombre, String composicion) {
        this.nombre = nombre;
        this.composicion = composicion;
        this.observaciones = new ArrayList<>();
    }

    // GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getComposicion() {
        return composicion;
    }

    public void setComposicion(String composicion) {
        this.composicion = composicion;
    }

    public List<Observacion> getObservaciones() {
        return observaciones;
    }

    // MÉTODOS
    public void agregarObservacion(Observacion observacion) {
        observaciones.add(observacion);
    }

    public void eliminarObservacion(Observacion observacion) {
        observaciones.remove(observacion);
    }

    public String calcularDesplazamiento(Observacion o1, Observacion o2) {
        double deltaLat = o2.getLatitud() - o1.getLatitud();
        double deltaLon = o2.getLongitud() - o1.getLongitud();
        double deltaDist = o2.getDistancia() - o1.getDistancia();

        return "Desplazamiento -> Latitud: " + deltaLat +
                ", Longitud: " + deltaLon +
                ", Distancia: " + deltaDist;
    }

    // Comparable (orden natural por nombre)
    @Override
    public int compareTo(CuerpoCeleste otro) {
        int cmp = this.nombre.compareToIgnoreCase(otro.nombre);
        if (cmp == 0) {
            cmp = this.composicion.compareToIgnoreCase(otro.composicion);
        }
        return cmp;
    }

    // equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CuerpoCeleste)) return false;
        CuerpoCeleste otro = (CuerpoCeleste) obj;
        return Objects.equals(nombre.toLowerCase(), otro.nombre.toLowerCase()) &&
                Objects.equals(composicion.toLowerCase(), otro.composicion.toLowerCase());
    }

    // hashCode
    @Override
    public int hashCode() {
        return Objects.hash(nombre.toLowerCase(), composicion.toLowerCase());
    }

    // toString
    @Override
    public String toString() {
        return "CuerpoCeleste{" +
                "nombre='" + nombre + '\'' +
                ", composicion='" + composicion + '\'' +
                ", observaciones=" + observaciones +
                '}';
    }
}