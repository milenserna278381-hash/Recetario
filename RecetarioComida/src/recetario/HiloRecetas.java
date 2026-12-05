package recetario;

public class HiloRecetas extends Thread {

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Revisando recetas... " + i);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Búsqueda interrumpida.");
                return;
            }
        }

        System.out.println("Búsqueda de recetas terminada.");
    }
}