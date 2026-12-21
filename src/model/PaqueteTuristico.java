package model;

import  java.util.ArrayList;
import java.util.List;

public class PaqueteTuristico {

    private String codigo;
    private String nombre;
    private int cupoMaximo;
    private List<Tour> tours;

    public PaqueteTuristico(String codigo, String nombre, int cupoMaximo) {
        this.codigo = codigo;
        this.nombre = nombre;
        setCupoMaximo(cupoMaximo);
        this.tours = new ArrayList<>();
    }

    public PaqueteTuristico(String codigo, String nombre, int cupoMaximo,
                            List<Tour> tours) {
        this(codigo, nombre, cupoMaximo);

        for(Tour tour : tours) {
            agregarTour(tour);
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCupoMaximo() {
        return cupoMaximo;
    }

    public void setCupoMaximo(int cupoMaximo) {
        if (cupoMaximo <= 0) {
            throw new IllegalArgumentException("El cupo debe ser mayor a cero.");
        }

        this.cupoMaximo = cupoMaximo;
    }

    public List<Tour> getTours() {
        return List.copyOf(tours);
    }

    public void agregarTour(Tour tour) {
        if (tour == null) {
            throw new IllegalArgumentException("El tour no puede ser nulo.");
        }

        tours.add(tour);
    }

    public double calcularPrecioTotal() {
        double total = 0;

        for (Tour tour : tours) {
            total += tour.getPrecio();
        }

        return total;
    }

    public int calcularDuracionTotal() {
        int total = 0;

        for (Tour tour : tours) {
            total += tour.getDuracionHoras();
        }

        return total;
    }

    @Override
    public String toString() {
        return "Codigo: " + codigo +
                ", Paquete: " + nombre +
                ", Cupo maximo: " + cupoMaximo +
                ", Cantidad de tours: " + tours.size() +
                ", Precio por persona: $" + calcularPrecioTotal() +
                ", Duracion: " + calcularDuracionTotal() + " horas";
    }
}
