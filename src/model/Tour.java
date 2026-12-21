package model;

public class Tour {

    private String codigo;
    private String nombre;
    private String tipo;
    private double precio;
    private int duracionHoras;
    private GuiaTuristico guia;

    public Tour(String codigo, String nombre, String tipo,
                double precio, int duracionHoras, GuiaTuristico guia) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.tipo = tipo;
        setPrecio(precio);
        setDuracionHoras(duracionHoras);
        this.guia = guia;


    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (!Double.isFinite(precio) || precio < 0) {
            throw new IllegalArgumentException("El precio debe ser valido y no negativo.");
        }

        this.precio = precio;

    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        if (duracionHoras <= 0) {
            throw new IllegalArgumentException("La duracion debe ser mayor a cero.");
        }

        this.duracionHoras = duracionHoras;
    }

    public GuiaTuristico getGuia() {
        return guia;
    }

    public void setGuia(GuiaTuristico guia) {
        this.guia = guia;
    }

    @Override
    public String toString() {
        return "Codigo: " + codigo +
                ", Tour: " + nombre +
                ", Tipo: " + tipo +
                ", Precio: $" + precio +
                ", Duracion: " + duracionHoras + " horas" +
                ", Guia: " + guia.getNombre() + " " + guia.getApellido();
    }
}


