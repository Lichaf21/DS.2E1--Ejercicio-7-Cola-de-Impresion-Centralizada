import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ColaImpresion cola = ColaImpresion.getInstancia();
        List<Thread> terminales = new ArrayList<>();
        for (int terminal = 1; terminal <= 3; terminal++) {
            final int id = terminal;
            Thread hilo = new Thread(() -> {
                for (int documento = 1; documento <= 2; documento++)
                    cola.encolar(new TrabajoImpresion("Informe-T" + id + "-" + documento + ".pdf", "Terminal " + id));
            });
            terminales.add(hilo);
            hilo.start();
        }
        for (Thread terminal : terminales) terminal.join();
        System.out.println("Documentos en espera: " + cola.pendientes());
        List<TrabajoImpresion> impresos = cola.procesarTodos();
        System.out.println("Orden procesado: " + impresos);
        System.out.println("Pendientes al finalizar: " + cola.pendientes());
    }
}
