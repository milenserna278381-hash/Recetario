package recetario;

public class PruebaHilos {

    public static void main(String[] args) {

        ControlRecetas control = new ControlRecetas();

        Thread hilo1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                control.procesarReceta();
            }
            System.out.println("Hilo 1 terminado.");
        });

        Thread hilo2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                control.procesarReceta();
            }
            System.out.println("Hilo 2 terminado.");
        });

        hilo1.start();
        hilo2.start();

        try {
            hilo1.join();
            hilo2.join();
        } catch (InterruptedException e) {
            System.out.println("Proceso interrumpido.");
            Thread.currentThread().interrupt();
        }

        System.out.println("Total esperado: 2000");
        System.out.println("Total obtenido: " + control.obtenerTotal());
    }
}