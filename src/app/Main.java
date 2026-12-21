package app;

import model.Rut;
import exceptions.RutInvalidoException;
import model.Direccion;
import model.Persona;
import interfaces.Registrable;
import model.Cliente;
import model.GuiaTuristico;
import model.Proveedor;
import java.util.ArrayList;
import java.util.List;
import model.Tour;
import model.PaqueteTuristico;
import model.Reserva;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        try {
            Rut rutValido = new Rut("12.345.612-2");
            System.out.println("RUT valido: " + rutValido);

        } catch (RutInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Rut rutInvalido = new Rut("23.823.192-5");
            System.out.println("RUT valido: " + rutInvalido);

        }catch (RutInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n=== PRUEBA DE COMPOSICION ===");

        try {
            Rut rut = new Rut("12.345.612-2");

            Direccion direccion = new Direccion(
                    "Los Molinos",  "146", "Llanquihue", "Los Lagos"
            );

            Persona persona = new Persona(
                    "Alice",
                    "Silva",
                    rut,
                    direccion,
                    "900000001",
                    "aliceSilva@ejemplo.com"
            );

            System.out.println(persona);

        } catch (RutInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n=== PRUEBA DE POLIMORFISMO ===");

        List<Registrable> registros = new ArrayList<>();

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

            GuiaTuristico guia = new GuiaTuristico(
                    "Camila", "Rojas",
                    new Rut("12.345.678-5"),
                    direccion, "900000002",
                    "camila@ejemplo.com", "Excursiones", "Ingles"
            );

            Proveedor proveedor = new Proveedor(
                    "Sofia", "Vargas",
                    new Rut("11.111.111-1"),
                    direccion, "900000003",
                    "sofia@ejemplo.com", "Transportes del Sur", "Transporte"
            );

            registros.add(cliente);
            registros.add(guia);
            registros.add(proveedor);

        } catch (RutInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        for (Registrable registro : registros) {
            registro.registrar();
            System.out.println(registro.mostrarDatos());
            System.out.println();
        }

        System.out.println("\n=== FILTRO DE CLIENTES ===");

        for (Registrable registro : registros) {
            if (registro instanceof Cliente) {
                System.out.println(registro.mostrarDatos());
            }
        }

        probarTurismo();
    }

    private static void probarTurismo() {

        System.out.println("\n=== PRUEBA DE TURISMO ===");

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

            GuiaTuristico guia = new GuiaTuristico(
                    "Camila", "Rojas",
                    new Rut("12.345.678-5"),
                    direccion, "900000002",
                    "camila@ejemplo.com", "Excursiones", "Ingles"
            );

            Tour tour1 = new Tour(
                    "T001", "Ruta Gastronomica", "Gastronomico",
                    20000, 2, guia
            );

            Tour tour2 = new Tour(
                    "T002", "Paseo Lago Llanquihue", "Lacustre",
                    25000, 3, guia
            );

            Tour tour3 = new Tour(
                    "T003", "Excursion Cultural", "Cultural",
                    15000, 2, guia
            );

            PaqueteTuristico paquete = new PaqueteTuristico(
                    "P001", "Experiencia Llanquihue", 10,
                    List.of(tour1, tour2, tour3)
            );

            System.out.println(paquete);


            for (Tour tour : paquete.getTours()) {
                System.out.println(tour);
            }

            Reserva reserva = new Reserva(
                    "R001", cliente, paquete,
                    LocalDateTime.of(2027, 1, 15, 9, 0),
                    3
            );

            System.out.println("\n=== RESERVA ===");
            System.out.println(reserva);

        } catch (RutInvalidoException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
