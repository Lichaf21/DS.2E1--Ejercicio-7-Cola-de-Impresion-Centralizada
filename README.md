# DS.2E1--Ejercicio-7-Cola-de-Impresi-n-Centralizada

&gt; **Explicación y Razonamiento de la Solución (para documentar):** Para coordinar el envío simultáneo de trabajos de impresión desde distintas terminales sin perder ni duplicar tareas, se aplicó el patrón **Singleton** en `ColaImpresion`.

* **Instancia Única Global:** Mantiene un único punto de control centralizado para la cola de la impresora física.
* **Garantía FIFO y Hilo-Seguridad:** Utiliza una cola de tareas (`pendientes`) y métodos totalmente sincronizados (`encolar`, `imprimirSiguiente`, `procesarTodos`), garantizando que las impresiones se ejecuten estrictamente en orden de llegada y evitando condiciones de carrera entre hilos.
*
* <img width="1280" height="468" alt="captura" src="https://github.com/user-attachments/assets/2be12a40-e9e6-46db-9e39-642288497cf5" />
