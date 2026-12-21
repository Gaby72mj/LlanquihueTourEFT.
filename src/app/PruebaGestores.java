package app;

import model.*;
import service.GestorPersonas;
import service.GestorReservas;
import exceptions.RutInvalidoException;
import java.time.LocalDateTime;
import java.util.List;

public class PruebaGestores {

    public static void main(String[] args) {

        GestorPersonas gestorPersonas = new GestorPersonas();
        GestorReservas gestorReservas = new GestorReservas();

        try {
            Direccion direccion = new Direccion(
                    "Los Molinos", "146", "Llanquihue", "Los Lagos"
            );

            Cliente cliente = new Cliente(
                    "Alice", "Silva",
                    new Rut("12.345.612-2"),
                    direccion, "900000001",
                    "aliceSilva@ejemplo.com", "Frecuente"
            );

            Cliente duplicado = new Cliente(
                    "Alice", "Silva",
                    new Rut("123456122"),
                    direccion, "900000001",
                    "aliceSilva@ejemplo.com", "Frecuente"
            );

            GuiaTuristico guia = new GuiaTuristico(
                    "Camila", "Rojas",
                    new Rut("12.345.678-5"),
                    direccion, "900000002",
                    "camila@ejemplo.com", "Excursiones", "Ingles"
            );

            System.out.println("=== PRUEBA GESTOR PERSONAS ===");

            System.out.println("Primer registro: " +
                    gestorPersonas.agregarPersona(cliente));

            System.out.println("Registro duplicado: " +
                    gestorPersonas.agregarPersona(duplicado));

            gestorPersonas.agregarPersona(guia);

            System.out.println(gestorPersonas);

            System.out.println("\n=== BUSQUEDA POR RUT ===");

            System.out.println(
                    gestorPersonas.buscarPorRut("12345612-2")
            );

            System.out.println("\n=== CLIENTES REGISTRADOS ===");

            for (Cliente c : gestorPersonas.obtenerClientes()) {
                System.out.println(c);
            }

            Tour tour = new Tour(
                    "T001", "Paseo Lago Llanquihue",
                    "Lacustre", 25000, 3, guia
            );

            PaqueteTuristico paquete = new PaqueteTuristico(
                    "P001", "Experiencia Llanquihue",
                    10, List.of(tour)
            );

            LocalDateTime fecha = LocalDateTime.of(
                    2027, 1, 15, 9, 0
            );

            System.out.println("\n=== PRUEBA GESTOR RESERVAS ===");

            Reserva reserva1 = new Reserva(
                    "R001", cliente, paquete, fecha, 7
            );

            System.out.println("Reserva aceptada: " +
                    gestorReservas.agregarReserva(reserva1));

            System.out.println("Cupos disponibles: " +
                    gestorReservas.calcularCuposDisponibles(paquete, fecha));

            System.out.println("Reserva duplicada: " +
                    gestorReservas.agregarReserva(reserva1));

            Reserva reserva2 = new Reserva(
                    "R002", cliente, paquete, fecha, 4
            );

            try {
                gestorReservas.agregarReserva(reserva2);

            } catch (IllegalArgumentException e) {
                System.out.println("Reserva rechazada: " + e.getMessage());
            }

            System.out.println(gestorReservas);

            System.out.println("Cupos disponibles: " +
                    gestorReservas.calcularCuposDisponibles(paquete, fecha));

        } catch (RutInvalidoException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
