package app;

import data.GestorDatos;
import model.*;
import service.GestorPersonas;
import java.io.IOException;
import java.util.List;

public class PruebaDatos {

    public static void main(String[] args) {

        try {
            GestorPersonas gestor = GestorDatos.cargarPersonas();

            List<Tour> tours = GestorDatos.cargarTours(gestor);

            List<PaqueteTuristico> paquetes =
                    GestorDatos.cargarPaquetes(tours);

            System.out.println("\n=== PERSONAS CARGADAS ===");

            for (Persona persona : gestor.getPersonas()) {
                System.out.println(persona);
            }

            System.out.println("\n=== TOURS CARGADOS ===");

            for (Tour tour : tours) {
                System.out.println(tour);
            }

            System.out.println("\n=== PAQUETES CARGADOS ===");

            for (PaqueteTuristico paquete : paquetes) {
                System.out.println(paquete);
            }

            System.out.println("\n=== RESUMEN ===");
            System.out.println("Personas: " + gestor.getPersonas().size());
            System.out.println("Tours: " + tours.size());
            System.out.println("Paquetes: " + paquetes.size());

        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
    }
}

