package utils;

public class RutValidator {

    public static boolean validar(String rut) {

        if (rut == null || rut.isBlank()) {
            return false;
        }

        rut = rut.replace(".", "").replace("-","").toUpperCase();

        if (!rut.matches("[0-9]{7,8}[0-9K]")) {
            return false;
        }

        String numero = rut.substring(0, rut.length() - 1);
        char digitoVerificador = rut.charAt(rut.length() - 1);

        int suma = 0;
        int multiplicador = 2;

        for (int i = numero.length() - 1; i >= 0; i--) {

            int digito = Character.getNumericValue(numero.charAt(i));

            suma += digito * multiplicador;

            multiplicador++;

            if (multiplicador > 7) {
                multiplicador = 2;
            }
        }
            int resultado = 11 - (suma % 11);

            char digitoCalculado;

            if (resultado == 11) {
                digitoCalculado = '0';
            } else if (resultado == 10) {
                digitoCalculado = 'K';
            } else {
                digitoCalculado = Character.forDigit(resultado, 10 );
            }

            return digitoCalculado == digitoVerificador;
    }
}
