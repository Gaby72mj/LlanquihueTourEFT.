package model;

public class Cliente extends Persona {

    private String tipoCliente;

    public Cliente(String nombre, String apellido, Rut rut,
                   Direccion direccion, String telefono, String correo,
                   String tipoCliente) {

        super(nombre, apellido, rut, direccion, telefono, correo);
        this.tipoCliente = tipoCliente;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    @Override
    public void registrar() {
        System.out.println("Cliente registrado: " + getNombre() + " " + getApellido());
    }

    @Override
    public String toString() {
        return super.toString() + ", Tipo de cliente: " + tipoCliente;
    }
}
