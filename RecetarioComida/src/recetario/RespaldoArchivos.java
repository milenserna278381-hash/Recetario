package recetario;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class RespaldoArchivos {

    public void crearRespaldo(String origen, String destino)
            throws IOException {

        try (FileInputStream entrada = new FileInputStream(origen);
             FileOutputStream salida = new FileOutputStream(destino)) {

            byte[] datos = new byte[1024];
            int cantidad;

            while ((cantidad = entrada.read(datos)) != -1) {
                salida.write(datos, 0, cantidad);
            }
        }
    }

    public void restaurarRespaldo(String origen, String destino)
            throws IOException {

        crearRespaldo(origen, destino);
    }
}