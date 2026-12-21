package model;

public class Proveedor extends Persona {

    private String nombreEmpresa;
    private String tipoServicio;

    public Proveedor(String nombre, String apellido, Rut rut,
                     Direccion direccion, String telefono, String correo,
                     String nombreEmpresa, String tipoServicio) {

        super(nombre, apellido, rut, direccion, telefono, correo);
        this.nombreEmpresa = nombreEmpresa;
        this.tipoServicio = tipoServicio;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    @Override
    public void registrar() {
        System.out.println("Proveedor registrado: " + nombreEmpresa);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Empresa: " + nombreEmpresa +
                ", Tipo de servicio: " + tipoServicio;
    }
}
