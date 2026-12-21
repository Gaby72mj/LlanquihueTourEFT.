package service;

import model.Reserva;
import model.PaqueteTuristico;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class GestorReservas {

    private List<Reserva> reservas;

    public GestorReservas() {
        reservas = new ArrayList<>();
    }

    public Reserva buscarPorCodigo(String codigo) {

        for (Reserva reserva : reservas) {
            if (reserva.getCodigo().equalsIgnoreCase(codigo)) {
                return reserva;
            }
        }

        return null;
    }

    public int calcularCuposDisponibles(PaqueteTuristico paquete,
                                        LocalDateTime fecha) {

        int ocupados = 0;

        for (Reserva reserva : reservas) {

            if (reserva.getPaquete().getCodigo().equalsIgnoreCase(paquete.getCodigo())
                    && reserva.getFecha().equals(fecha)) {

                ocupados += reserva.getCantidadPersonas();
            }
        }

        return Math.max(0, paquete.getCupoMaximo() - ocupados);
    }

    public boolean agregarReserva(Reserva reserva) {

        if (reserva == null || reserva.getCodigo() == null
                || reserva.getCodigo().isBlank()) {
            throw new IllegalArgumentException("La reserva debe tener un codigo.");
        }

        if (buscarPorCodigo(reserva.getCodigo()) != null) {
            return false;
        }

        int disponibles = calcularCuposDisponibles(
                reserva.getPaquete(),
                reserva.getFecha()
        );

        if (reserva.getCantidadPersonas() > disponibles) {
            throw new IllegalArgumentException("No hay suficientes cupos disponibles.");
        }

        reservas.add(reserva);

        return true;
    }

    public List<Reserva> getReservas() {
        return List.copyOf(reservas);
    }

    @Override
    public String toString() {
        return "Cantidad de reservas: " + reservas.size();
    }
}
