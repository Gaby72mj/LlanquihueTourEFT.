package app;

import data.GestorDatos;
import model.*;
import service.GestorPersonas;
import service.GestorReservas;
import ui.MenuPrincipal;
import javax.swing.*;
import java.io.IOException;
import java.util.List;

public class Aplicacion {

    public static void main(String[] args) {

        try {
            GestorPersonas personas = GestorDatos.cargarPersonas();
            List<Tour> tours = GestorDatos.cargarTours(personas);
            List<PaqueteTuristico> paquetes =
                    GestorDatos.cargarPaquetes(tours);

            GestorReservas reservas = new GestorReservas();

            SwingUtilities.invokeLater(() ->
                    new MenuPrincipal(personas, reservas, tours, paquetes)
                            .mostrarMenu()
            );

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}