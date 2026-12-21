package model;

import interfaces.Registrable;

public class Persona implements Registrable {

    private String nombre;
    private String apellido;
    private Rut rut;
    private Direccion direccion;
    private String telefono;
    private String correo;

    public Persona(String nombre, String apellido, Rut rut,
                   Direccion direccion, String telefono, String correo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.rut = rut;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " " + apellido +
                ", RUT: " + rut +
                ", Direccion: " + direccion +
                ", Telefono: " + telefono +
                ", Correo: " + correo;
    }

    @Override
    public void registrar() {
        System.out.println("Persona registrada: " + nombre + " " + apellido);
    }

    @Override
    public String mostrarDatos() {
        return toString();
    }
}
