package service;

import model.Persona;
import model.Cliente;
import java.util.ArrayList;
import java.util.List;

public class GestorPersonas {

    private List<Persona> personas;

    public GestorPersonas() {
        personas = new ArrayList<>();
    }

    private String normalizarRut(String rut) {
        return rut.replace(".", "")
                .replace("-", "")
                        .toUpperCase();
    }

    public Persona buscarPorRut(String rut) {

        if (rut == null) {
            return null;
        }

        String rutBuscado = normalizarRut(rut);

        for (Persona persona : personas) {
            if (normalizarRut(persona.getRut().getValor()).equals(rutBuscado)) {
                return persona;
            }
        }

        return null;
    }

    public boolean agregarPersona(Persona persona) {

        if (persona == null || persona.getRut() == null) {
            throw new IllegalArgumentException("La persona debe tener un RUT.");
        }

        if (buscarPorRut(persona.getRut().getValor()) != null) {
            return false;
        }

        personas.add(persona);
        persona.registrar();

        return true;
    }


    public List<Persona> getPersonas() {
        return List.copyOf(personas);
    }

    public List<Cliente> obtenerClientes() {

        List<Cliente> clientes = new ArrayList<>();

        for (Persona persona : personas) {
            if (persona instanceof Cliente cliente) {
                clientes.add(cliente);
            }
        }

        return clientes;
    }

    @Override
    public String toString() {
        return "Cantidad de personas registradas: " + personas.size();
    }
}
