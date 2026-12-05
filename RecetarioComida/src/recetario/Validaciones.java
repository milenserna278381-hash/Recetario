package recetario;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Validaciones {

    public boolean validarCodigo(String codigo) {
        return codigo.matches("[A-Za-z0-9]{3,10}");
    }

    public boolean validarNombre(String nombre) {
        return nombre.matches("[A-Za-zÁÉÍÓÚáéíóúÑñ ]{3,40}");
    }

    public boolean validarTiempo(String tiempo) {
        return tiempo.matches("[1-9][0-9]{0,2}");
    }

    public boolean validarCantidad(String cantidad) {
        return cantidad.matches("[0-9]+(\\.[0-9]+)?");
    }

    public String buscarPalabra(String texto, String palabra) {
        Pattern patron = Pattern.compile(
                Pattern.quote(palabra),
                Pattern.CASE_INSENSITIVE
        );

        Matcher coincidencia = patron.matcher(texto);

        int total = 0;

        while (coincidencia.find()) {
            total++;
        }

        return "Coincidencias encontradas: " + total;
    }
}