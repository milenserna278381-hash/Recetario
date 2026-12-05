package recetario;

import java.io.RandomAccessFile;
import java.io.IOException;

public class ArchivoRecetas {

    private static final String ARCHIVO = "recetas.dat";

    private static final int CODIGO = 10;
    private static final int NOMBRE = 40;
    private static final int TIPO = 15;
    private static final int INGREDIENTES = 200;

    private static final int TAM_REGISTRO =
            (CODIGO + NOMBRE + TIPO + INGREDIENTES) * 2 + 4;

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
                        String tipo, int tiempo,
                        String ingredientes) throws IOException {

        try (RandomAccessFile archivo =
                     new RandomAccessFile(ARCHIVO, "rw")) {

            archivo.seek(archivo.length());

            escribirTexto(archivo, codigo, CODIGO);
            escribirTexto(archivo, nombre, NOMBRE);
            escribirTexto(archivo, tipo, TIPO);
            archivo.writeInt(tiempo);
            escribirTexto(archivo, ingredientes, INGREDIENTES);
        }
    }
    
    private String leerTexto(RandomAccessFile archivo, int longitud)
            throws IOException {

        StringBuilder texto = new StringBuilder();

        for (int i = 0; i < longitud; i++) {
            texto.append(archivo.readChar());
        }

        return texto.toString().trim();
    }

    public Object[][] listar() throws IOException {

        java.io.File archivoFisico = new java.io.File(ARCHIVO);

        if (!archivoFisico.exists()) {
            return new Object[0][5];
        }

        try (RandomAccessFile archivo =
                     new RandomAccessFile(ARCHIVO, "r")) {

            int total = (int) (archivo.length() / TAM_REGISTRO);
            Object[][] datos = new Object[total][5];

            archivo.seek(0);

            for (int i = 0; i < total; i++) {
                datos[i][0] = leerTexto(archivo, CODIGO);
                datos[i][1] = leerTexto(archivo, NOMBRE);
                datos[i][2] = leerTexto(archivo, TIPO);
                datos[i][3] = archivo.readInt();
                datos[i][4] = leerTexto(archivo, INGREDIENTES);
            }

            return datos;
        }
    }
public void eliminar(String codigoBuscado) throws IOException {

    java.io.File original = new java.io.File(ARCHIVO);
    java.io.File temporal = new java.io.File("recetas_temp.dat");

    try (RandomAccessFile entrada =
                 new RandomAccessFile(original, "r");
         RandomAccessFile salida =
                 new RandomAccessFile(temporal, "rw")) {

        salida.setLength(0);

        while (entrada.getFilePointer() < entrada.length()) {

            String codigo = leerTexto(entrada, CODIGO);
            String nombre = leerTexto(entrada, NOMBRE);
            String tipo = leerTexto(entrada, TIPO);
            int tiempo = entrada.readInt();
            String ingredientes = leerTexto(entrada, INGREDIENTES);

            if (!codigo.equalsIgnoreCase(codigoBuscado)) {
                escribirTexto(salida, codigo, CODIGO);
                escribirTexto(salida, nombre, NOMBRE);
                escribirTexto(salida, tipo, TIPO);
                salida.writeInt(tiempo);
                escribirTexto(salida, ingredientes, INGREDIENTES);
            }
        }
    }

    if (original.exists() && !original.delete()) {
        temporal.delete();
        throw new IOException("No se pudo actualizar el archivo.");
    }

    if (!temporal.renameTo(original)) {
        throw new IOException("No se pudo guardar el archivo actualizado.");
    }
}
public void modificar(String codigoBuscado, String nuevoNombre,
        String nuevoTipo, int nuevoTiempo,
        String nuevosIngredientes) throws IOException {

    java.io.File original = new java.io.File(ARCHIVO);
    java.io.File temporal = new java.io.File("recetas_temp.dat");

    boolean encontrado = false;

    try (RandomAccessFile entrada =
                 new RandomAccessFile(original, "r");
         RandomAccessFile salida =
                 new RandomAccessFile(temporal, "rw")) {

        salida.setLength(0);

        while (entrada.getFilePointer() < entrada.length()) {

            String codigo = leerTexto(entrada, CODIGO);
            String nombre = leerTexto(entrada, NOMBRE);
            String tipo = leerTexto(entrada, TIPO);
            int tiempo = entrada.readInt();
            String ingredientes = leerTexto(entrada, INGREDIENTES);

            if (codigo.equalsIgnoreCase(codigoBuscado)) {
                nombre = nuevoNombre;
                tipo = nuevoTipo;
                tiempo = nuevoTiempo;
                ingredientes = nuevosIngredientes;
                encontrado = true;
            }

            escribirTexto(salida, codigo, CODIGO);
            escribirTexto(salida, nombre, NOMBRE);
            escribirTexto(salida, tipo, TIPO);
            salida.writeInt(tiempo);
            escribirTexto(salida, ingredientes, INGREDIENTES);
        }
    }

    if (!encontrado) {
        temporal.delete();
        throw new IOException("No se encontró la receta.");
    }

    if (original.exists() && !original.delete()) {
        temporal.delete();
        throw new IOException("No se pudo actualizar el archivo.");
    }

    if (!temporal.renameTo(original)) {
        throw new IOException("No se pudo guardar el archivo actualizado.");
    }
}
}