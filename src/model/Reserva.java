package model;

import java.time.LocalDateTime;

public class Reserva {

    private String codigo;
    private Cliente cliente;
    private PaqueteTuristico paquete;
    private LocalDateTime fecha;
    private int cantidadPersonas;

    public Reserva(String codigo, Cliente cliente, PaqueteTuristico paquete,
                   LocalDateTime fecha, int cantidadPersonas) {

        this.codigo = codigo;
        setCliente(cliente);
        setFecha(fecha);
        setPaquete(paquete);
        setCantidadPersonas(cantidadPersonas);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo.");
        }

        this.cliente = cliente;
    }

    public PaqueteTuristico getPaquete() {
        return paquete;
    }

    public void setPaquete(PaqueteTuristico paquete) {
        if (paquete == null) {
            throw new IllegalArgumentException("El paquete no puede ser nulo.");
        }

        if (cantidadPersonas > paquete.getCupoMaximo()) {
            throw new IllegalArgumentException("La cantidad supera el cupo maximo.");
        }

        this.paquete = paquete;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha no puede ser nula.");
        }

        this.fecha = fecha;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(int cantidadPersonas) {

        if (cantidadPersonas <= 0) {
            throw new IllegalArgumentException("La cantidad de personas debe ser mayor a cero.");
        }

        if (cantidadPersonas > paquete.getCupoMaximo()) {
            throw new IllegalArgumentException("La cantidad supera el cupo maximo.");
        }

        this.cantidadPersonas = cantidadPersonas;
    }

    public double calcularPrecioTotal() {
        return paquete.calcularPrecioTotal() * cantidadPersonas;
    }

    @Override
    public String toString() {
        return "Codigo reserva: " + codigo +
                ", Cliente: " + cliente.getNombre() + " " + cliente.getApellido() +
                ", Paquete: " + paquete.getNombre() +
                ", Fecha: " + fecha +
                ", Personas: " + cantidadPersonas +
                ", Precio total: $" + calcularPrecioTotal();
    }
}
