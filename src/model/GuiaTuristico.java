package model;

public class GuiaTuristico extends Persona {

    private String especialidad;
    private String idioma;

    public GuiaTuristico(String nombre, String apellido, Rut rut,
                         Direccion direccion, String telefono, String correo,
                         String especialidad, String idioma) {

        super(nombre, apellido, rut, direccion, telefono, correo);
        this.especialidad = especialidad;
        this.idioma = idioma;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    @Override
    public void registrar() {
        System.out.println("Guia turistico registrado: " + getNombre() + " " + getApellido());
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Especialidad: " + especialidad +
                ", Idioma: " + idioma;
    }
}
