import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public final class ColaImpresion {
    private static final ColaImpresion INSTANCIA = new ColaImpresion();
    private final Queue<TrabajoImpresion> pendientes = new ArrayDeque<>();
    private final List<TrabajoImpresion> procesados = new ArrayList<>();
    private ColaImpresion() { }
    public static ColaImpresion getInstancia() { return INSTANCIA; }

    public synchronized void encolar(TrabajoImpresion trabajo) { pendientes.add(trabajo); }
    public synchronized TrabajoImpresion imprimirSiguiente() {
        TrabajoImpresion trabajo = pendientes.poll();
        if (trabajo != null) {
            procesados.add(trabajo);
            System.out.println("Imprimiendo " + trabajo.nombreArchivo() + " (" + trabajo.autor() + ")");
        }
        return trabajo;
    }
    public synchronized List<TrabajoImpresion> procesarTodos() {
        while (!pendientes.isEmpty()) imprimirSiguiente();
        return List.copyOf(procesados);
    }
    public synchronized List<TrabajoImpresion> trabajosProcesados() { return List.copyOf(procesados); }
    public synchronized int pendientes() { return pendientes.size(); }
}
