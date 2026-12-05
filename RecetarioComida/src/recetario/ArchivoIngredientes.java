package recetario;

import java.io.RandomAccessFile;
import java.io.IOException;

public class ArchivoIngredientes {

    private static final String ARCHIVO = "ingredientes.dat";

    private static final int CODIGO = 10;
    private static final int NOMBRE = 40;
    private static final int UNIDAD = 15;

    private static final int TAM_REGISTRO =
            (CODIGO + NOMBRE + UNIDAD) * 2 + 8;

    private void escribirTexto(RandomAccessFile archivo,
                               String texto, int longitud)
            throws IOException {

        StringBuilder dato = new StringBuilder(texto);

        if (dato.length() > longitud) {
            dato.setLength(longitud);
        }

        while (dato.length() < longitud) {
            dato.append(' ');
        }

        archivo.writeChars(dato.toString());
    }

    public void guardar(String codigo, String nombre,
                        double cantidad, String unidad)
            throws IOException {

        try (RandomAccessFile archivo =
                     new RandomAccessFile(ARCHIVO, "rw")) {

            archivo.seek(archivo.length());

            escribirTexto(archivo, codigo, CODIGO);
            escribirTexto(archivo, nombre, NOMBRE);
            archivo.writeDouble(cantidad);
            escribirTexto(archivo, unidad, UNIDAD);
        }
    }
}