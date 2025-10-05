/**
 * Autor: Henry Guzmán
 * Fecha: 03/10/2025
 * Descripción: Ejercicio No. 5 - Poliformismo con Herencia
 * Curso: Programación orientada a objetos
 */
import java.util.ArrayList;
import java.util.List;

public class ControladorSO{
    /**
     * Atributos
     */
    private List<Proceso> listaProcesos;
    private int nextPid;

    /**
     * Constructores
     */
    public ControladorSO() {
        this.listaProcesos = new ArrayList<>();
        this.nextPid = 1;
    }

    /**
     * Crea un proceso CPU y lo agrega a la lista de procesos.
     * @param nombre nombre del proceso
     * @param usoCPU uso de CPU (0-100)
     * @param tiempoEjecucion tiempo estimado en segundos
     * @param tipoCalculo descripción del cálculo
     * @return el ProcesoCPU creado
     */
    public Proceso crearProcesoCPU(String nombre, int usoCPU, int tiempoEjecucion, String tipoCalculo){
        ProcesoCPU p = new ProcesoCPU(nextPid++, nombre, usoCPU, tiempoEjecucion, tipoCalculo);
        listaProcesos.add(p);
        return p;
    }

    /**
     * Crea un proceso I/O y lo agrega a la lista de procesos.
     * @param nombre nombre del proceso
     * @param dispositivo dispositivo asociado (disco, red, etc.)
     * @param tipoOperacion Lectura o Escritura
     * @param velocidadTransferencia velocidad en KB/s
     * @return el ProcesoIO creado
     */
    public Proceso crearProcesoIO(String nombre, String dispositivo, String tipoOperacion, int velocidadTransferencia){
        ProcesoIO p = new ProcesoIO(nextPid++, nombre, dispositivo, tipoOperacion, velocidadTransferencia);
        listaProcesos.add(p);
        return p;
    }

    /**
     * Crea un proceso daemon y lo agrega a la lista de procesos.
     * @param nombre nombre del daemon
     * @param servicio servicio que realiza
     * @param intervaloMonitoreo intervalo de monitoreo en segundos
     * @param siempreActivo true si debe estar siempre listo
     * @param nivelPrioridad prioridad del daemon
     * @return el ProcesoDaemon creado
     */
    public Proceso crearProcesoDaemon(String nombre, String servicio, int intervaloMonitoreo, boolean siempreActivo, String nivelPrioridad){
        ProcesoDaemon p = new ProcesoDaemon(nextPid++, nombre, servicio, intervaloMonitoreo, siempreActivo, nivelPrioridad);
        listaProcesos.add(p);
        return p;
    }

    /**
     * Devuelve una copia de la lista de procesos registrados.
     * @return lista de procesos
     */
    public List<Proceso> listarProcesos(){
        return new ArrayList<>(listaProcesos);
    }

    /**
     * Busca un proceso por su PID.
     * @param pid identificador del proceso
     * @return el proceso si existe, o null si no existe
     */
    public Proceso buscarPorPid(int pid){
        for (Proceso p : listaProcesos){
            if (p.getPid() == pid) return p;
        }
        return null;
    }

    /**
     * Suspende un proceso si existe y no está terminado.
     * @param pid identificador del proceso
     * @return true si se suspendió, false si no existe o ya está terminado
     */
    public boolean suspenderProceso(int pid){
        Proceso p = buscarPorPid(pid);
        if (p != null && !"Terminado".equals(p.getEstado())){
            p.suspender();
            return true;
        }
        return false;
    }

    /**
     * Termina un proceso si existe y no está terminado.
     * @param pid identificador del proceso
     * @return true si se terminó, false si no existe o ya está terminado
     */
    public boolean terminarProceso(int pid){
        Proceso p = buscarPorPid(pid);
        if (p != null && !"Terminado".equals(p.getEstado())){
            p.terminar();
            return true;
        }
        return false;
    }

    /**
     * Bloquea un proceso I/O identificado por PID.
     * @param pid identificador del proceso
     * @return true si se bloqueó, false si no existe o no es I/O
     */
    public boolean bloquearIO(int pid){
        Proceso p = buscarPorPid(pid);
        if (p instanceof ProcesoIO) {
            ((ProcesoIO)p).bloquear();
            p.setEstado("Suspendido");
            return true;
        }
        return false;
    }

    /**
     * Desbloquea un proceso I/O identificado por PID.
     * @param pid identificador del proceso
     * @return true si se desbloqueó, false si no existe o no es I/O
     */
    public boolean desbloquearIO(int pid){
        Proceso p = buscarPorPid(pid);
        if (p instanceof ProcesoIO) {
            ((ProcesoIO)p).desbloquear();
            return true;
        }
        return false;
    }

    /**
     * Aplica optimización a un proceso CPU identificado por PID.
     * @param pid identificador del proceso
     * @return true si se optimizó, false si no existe o no es CPU
     */
    public boolean optimizarCPU(int pid){
        Proceso p = buscarPorPid(pid);
        if (p instanceof ProcesoCPU) {
            ((ProcesoCPU)p).optimizar();
            return true;
        }
        return false;
    }

    /**
     * Cambia el intervalo de un proceso daemon identificado por PID.
     * @param pid identificador del proceso
     * @param nuevoIntervalo nuevo intervalo en segundos
     * @return true si se cambió, false si no existe o no es daemon
     */
    public boolean cambiarIntervaloDaemon(int pid, int nuevoIntervalo){
        Proceso p = buscarPorPid(pid);
        if (p instanceof ProcesoDaemon){
            ((ProcesoDaemon)p).cambiarIntervalo(nuevoIntervalo);
            return true;
        }
        return false;
    }

    /**
     * Ejecuta (simula) todos los procesos no terminados.
     * No devuelve valor.
     */
    public void ejecutarTodos(){
        for (Proceso p : listaProcesos) {
            if (!"Terminado".equals(p.getEstado())) {
                p.ejecutar();
            }
        }
    }
}
