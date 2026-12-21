package ui;

import model.*;
        import service.GestorPersonas;
import service.GestorReservas;
import javax.swing.*;
        import java.util.List;

public class MenuPrincipal {

    private GestorPersonas gestorPersonas;
    private GestorReservas gestorReservas;
    private List<Tour> tours;
    private List<PaqueteTuristico> paquetes;

    public MenuPrincipal(GestorPersonas gestorPersonas,
                         GestorReservas gestorReservas,
                         List<Tour> tours,
                         List<PaqueteTuristico> paquetes) {

        this.gestorPersonas = gestorPersonas;
        this.gestorReservas = gestorReservas;
        this.tours = tours;
        this.paquetes = paquetes;
    }

    public void mostrarMenu() {

        String[] opciones = {
                "Mostrar personas",
                "Buscar persona por RUT",
                "Mostrar tours",
                "Mostrar paquetes",
                "Mostrar reservas",
                "Salir"
        };

        while (true) {

            String opcion = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione una opcion:",
                    "Llanquihue Tour EFT",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (opcion == null || opcion.equals("Salir")) {
                break;
            }

            switch (opcion) {
                case "Mostrar personas":
                    mostrarLista(gestorPersonas.getPersonas(), "Personas");
                    break;

                case "Buscar persona por RUT":
                    buscarPersona();
                    break;

                case "Mostrar tours":
                    mostrarLista(tours, "Tours");
                    break;

                case "Mostrar paquetes":
                    mostrarLista(paquetes, "Paquetes turisticos");
                    break;

                case "Mostrar reservas":
                    mostrarLista(gestorReservas.getReservas(), "Reservas");
                    break;
            }
        }
    }

    private void mostrarLista(List<?> elementos, String titulo) {

        if (elementos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay registros.");
            return;
        }

        StringBuilder contenido = new StringBuilder();

        for (Object elemento : elementos) {
            contenido.append(elemento).append("\n\n");
        }

        JTextArea area = new JTextArea(contenido.toString(), 15, 60);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        JOptionPane.showMessageDialog(
                null,
                new JScrollPane(area),
                titulo,
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void buscarPersona() {

        String rut = JOptionPane.showInputDialog(
                null, "Ingrese el RUT:"
        );

        if (rut == null) {
            return;
        }

        Persona persona = gestorPersonas.buscarPorRut(rut);

        if (persona == null) {
            JOptionPane.showMessageDialog(null, "Persona no encontrada.");
        } else {
            mostrarLista(List.of(persona), "Persona encontrada");
        }
    }
}