package model;

import exceptions.RutInvalidoException;
import utils.RutValidator;

public class Rut {

    private String valor;

    public Rut(String valor) throws RutInvalidoException {
        setValor(valor);
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) throws RutInvalidoException {

        if (!RutValidator.validar(valor)) {
            throw new RutInvalidoException("El RUT ingresado no es valido.");
        }

        this.valor = valor;
    }

    @Override
    public String toString() {
        return valor;
    }
}
