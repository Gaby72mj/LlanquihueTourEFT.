package data;

import model.*;
import service.GestorPersonas;
import exceptions.RutInvalidoException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;

public class GestorDatos {

    public static GestorPersonas cargarPersonas() throws IOException {

        GestorPersonas gestor = new GestorPersonas();

    List<String> lineas = Files.readAllLines(
            Path.of("resources", "personas.txt")
    );

    for(String linea :lineas) {

        if (linea.isBlank()) {
            continue;
        }

        String[] datos = linea.split(";", -1);

        if (datos.length != 12) {
            System.out.println("Registro incorrecto: " + linea);
            continue;
        }

        try {
            Rut rut = new Rut(datos[3]);

            Direccion direccion = new Direccion(
                    datos[4], datos[5], datos[6], datos[7]
            );

            Persona persona;

            switch (datos[0]) {
                case "Cliente":
                    persona = new Cliente(
                            datos[1], datos[2], rut, direccion,
                            datos[8], datos[9], datos[10]
                    );
                    break;

                case "Guia":
                    persona = new GuiaTuristico(
                            datos[1], datos[2], rut, direccion,
                            datos[8], datos[9], datos[10], datos[11]
                    );
                    break;

                case "Proveedor":
                    persona = new Proveedor(
                            datos[1], datos[2], rut, direccion,
                            datos[8], datos[9], datos[10], datos[11]
                    );
                    break;

                default:
                    System.out.println("Tipo de persona desconocido: " + datos[0]);
                    continue;
            }

            if (!gestor.agregarPersona(persona)) {
                System.out.println("RUT duplicado: " + rut);
            }

        } catch (RutInvalidoException | IllegalArgumentException e) {
            System.out.println("Error en registro: " + e.getMessage());
        }
    }

     return gestor;

   }

    public static List<Tour> cargarTours(GestorPersonas gestor) throws IOException {

        List<Tour> tours = new ArrayList<>();

        List<String> lineas = Files.readAllLines(
                Path.of("resources", "tours.txt")
        );

        for (String linea : lineas) {

            if (linea.isBlank()) {
                continue;
            }

            String[] datos = linea.split(";", -1);

            if (datos.length != 6) {
                System.out.println("Tour incorrecto: " + linea);
                continue;
            }

            try {
                Persona persona = gestor.buscarPorRut(datos[5]);

                if (!(persona instanceof GuiaTuristico guia)) {
                    System.out.println("Guia no encontrado: " + datos[5]);
                    continue;
                }

                Tour tour = new Tour(
                        datos[0],
                        datos[1],
                        datos[2],
                        Double.parseDouble(datos[3]),
                        Integer.parseInt(datos[4]),
                        guia
                );

                tours.add(tour);

            } catch (IllegalArgumentException e) {
                System.out.println("Error en tour: " + e.getMessage());
            }
        }

        return tours;
    }

    public static List<PaqueteTuristico> cargarPaquetes(List<Tour> tours) throws IOException {

        List<PaqueteTuristico> paquetes = new ArrayList<>();

        List<String> lineas = Files.readAllLines(
                Path.of("resources", "paquetes.txt")
        );

        for (String linea : lineas) {

            if (linea.isBlank()) {
                continue;
            }

            String[] datos = linea.split(";", -1);

            if (datos.length != 4) {
                System.out.println("Paquete incorrecto: " + linea);
                continue;
            }

            try {
                PaqueteTuristico paquete = new PaqueteTuristico(
                        datos[0],
                        datos[1],
                        Integer.parseInt(datos[2])
                );

                String[] codigos = datos[3].split(",", -1);

                for (String codigo : codigos) {

                    Tour encontrado = null;

                    for (Tour tour : tours) {
                        if (tour.getCodigo().equalsIgnoreCase(codigo.trim())) {
                            encontrado = tour;
                            break;
                        }
                    }

                    if (encontrado == null) {
                        throw new IllegalArgumentException(
                                "Tour no encontrado: " + codigo
                        );
                    }

                    paquete.agregarTour(encontrado);
                }

                paquetes.add(paquete);

            } catch (IllegalArgumentException e) {
                System.out.println("Error en paquete: " + e.getMessage());
            }
        }

        return paquetes;
    }
}
