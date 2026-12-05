package recetario;

public class ControlRecetas {

    private int recetasProcesadas = 0;

    public synchronized void procesarReceta() {
        recetasProcesadas++;
    }

    public synchronized int obtenerTotal() {
        return recetasProcesadas;
    }
}