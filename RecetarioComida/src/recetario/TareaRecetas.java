package recetario;

public class TareaRecetas implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Procesando ingredientes... " + i);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Proceso interrumpido.");
                return;
            }
        }

        System.out.println("Proceso de ingredientes terminado.");
    }
}