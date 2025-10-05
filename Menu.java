/**
 * Autor: Henry Guzmán
 * Fecha: 03/10/2025
 * Descripción: Ejercicio No. 5 - Poliformismo con Herencia
 * Curso: Programación orientada a objetos
 */
import java.util.List;
import java.util.Scanner;

public class Menu {

    /**
     * Punto de entrada (vista). Contiene el bucle del menú y todas las salidas por consola.
     * El método crea el único controlador (ControladorSO) y mantiene el ciclo del menú hasta
     * que el usuario elige salir (opción 0). No utiliza while(true).
     * @param args argumentos de línea de comandos (no se usan)
     */
    public static void main(String[] args){
        ControladorSO controlador = new ControladorSO();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Sistema de Procesos - CC2008 ===");
        int opcion = -1;

        while (opcion != 0){
            System.out.println("\nOpciones:");
            System.out.println("1 - Crear Proceso CPU");
            System.out.println("2 - Crear Proceso I/O");
            System.out.println("3 - Crear Proceso Daemon");
            System.out.println("4 - Listar procesos");
            System.out.println("5 - Buscar proceso por PID");
            System.out.println("6 - Suspender proceso (por PID)");
            System.out.println("7 - Terminar proceso (por PID)");
            System.out.println("8 - Bloquear proceso I/O (por PID)");
            System.out.println("9 - Desbloquear proceso I/O (por PID)");
            System.out.println("10 - Optimizar Proceso CPU (por PID)");
            System.out.println("11 - Cambiar intervalo Daemon (por PID)");
            System.out.println("12 - Ejecutar todos (simular)");
            System.out.println("0 - Salir");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero(scanner);

            switch (opcion){
                case 1:
                    System.out.print("Nombre del proceso CPU: ");
                    String nombreCPU = scanner.nextLine().trim();
                    System.out.print("Uso CPU (0-100): ");
                    int uso = leerEntero(scanner);
                    System.out.print("Tiempo estimado (s): ");
                    int tiempo = leerEntero(scanner);
                    System.out.print("Tipo de cálculo: ");
                    String tipo = scanner.nextLine().trim();
                    Proceso cpu = controlador.crearProcesoCPU(nombreCPU, uso, tiempo, tipo);
                    System.out.println("Proceso CPU creado: " + cpu);
                    break;
                case 2:
                    System.out.print("Nombre del proceso I/O: ");
                    String nombreIO = scanner.nextLine().trim();
                    System.out.print("Dispositivo (ej. disco, red): ");
                    String dispositivo = scanner.nextLine().trim();
                    System.out.print("Tipo de operación (Lectura/Escritura): ");
                    String tipoOp = scanner.nextLine().trim();
                    System.out.print("Velocidad transferencia (KB/s): ");
                    int vel = leerEntero(scanner);
                    Proceso io = controlador.crearProcesoIO(nombreIO, dispositivo, tipoOp, vel);
                    System.out.println("Proceso I/O creado: " + io);
                    break;
                case 3:
                    System.out.print("Nombre del daemon: ");
                    String nombreD = scanner.nextLine().trim();
                    System.out.print("Servicio: ");
                    String servicio = scanner.nextLine().trim();
                    System.out.print("Intervalo monitoreo (s): ");
                    int intervalo = leerEntero(scanner);
                    System.out.print("¿Siempre activo? (1 = Sí, otro = No): ");
                    int respuesta = leerEntero(scanner);
                    boolean siempre = (respuesta == 1);
                    System.out.print("Nivel prioridad (Alta/Media/Baja): ");
                    String prioridad = scanner.nextLine().trim();
                    Proceso d = controlador.crearProcesoDaemon(nombreD, servicio, intervalo, siempre, prioridad);
                    System.out.println("Daemon creado: " + d);
                    break;
                case 4:
                    List<Proceso> lista = controlador.listarProcesos();
                    if (lista.isEmpty()) {
                        System.out.println("No hay procesos registrados.");
                    } else {
                        System.out.println("Procesos registrados:");
                        for (Proceso p : lista) {
                            System.out.println(p);
                        }
                    }
                    break;
                case 5:
                    System.out.print("Ingrese PID a buscar: ");
                    int pidBuscar = leerEntero(scanner);
                    Proceso pBus = controlador.buscarPorPid(pidBuscar);
                    if (pBus == null) {
                        System.out.println("No se encontró proceso con PID " + pidBuscar);
                    } else {
                        System.out.println("Proceso encontrado:");
                        System.out.println(pBus);
                    }
                    break;
                case 6:
                    System.out.print("Ingrese PID a suspender: ");
                    int pidSusp = leerEntero(scanner);
                    boolean okSusp = controlador.suspenderProceso(pidSusp);
                    if (okSusp) System.out.println("Proceso " + pidSusp + " suspendido.");
                    else System.out.println("No se pudo suspender (PID no existe o ya terminado).");
                    break;
                case 7:
                    System.out.print("Ingrese PID a terminar: ");
                    int pidTerm = leerEntero(scanner);
                    boolean okTerm = controlador.terminarProceso(pidTerm);
                    if (okTerm) System.out.println("Proceso " + pidTerm + " terminado.");
                    else System.out.println("No se pudo terminar (PID no existe o ya terminado).");
                    break;
                case 8:
                    System.out.print("Ingrese PID de proceso I/O a bloquear: ");
                    int pidBlk = leerEntero(scanner);
                    boolean okBlk = controlador.bloquearIO(pidBlk);
                    if (okBlk) System.out.println("Proceso I/O " + pidBlk + " bloqueado.");
                    else System.out.println("No se pudo bloquear (PID no existe o no es I/O).");
                    break;
                case 9:
                    System.out.print("Ingrese PID de proceso I/O a desbloquear: ");
                    int pidUnblk = leerEntero(scanner);
                    boolean okUnblk = controlador.desbloquearIO(pidUnblk);
                    if (okUnblk) System.out.println("Proceso I/O " + pidUnblk + " desbloqueado.");
                    else System.out.println("No se pudo desbloquear (PID no existe o no es I/O).");
                    break;
                case 10:
                    System.out.print("Ingrese PID de proceso CPU a optimizar: ");
                    int pidOpt = leerEntero(scanner);
                    boolean okOpt = controlador.optimizarCPU(pidOpt);
                    if (okOpt) System.out.println("Proceso CPU " + pidOpt + " optimizado.");
                    else System.out.println("No se pudo optimizar (PID no existe o no es CPU).");
                    break;
                case 11:
                    System.out.print("Ingrese PID de daemon: ");
                    int pidInt = leerEntero(scanner);
                    System.out.print("Ingrese nuevo intervalo (s): ");
                    int nuevo = leerEntero(scanner);
                    boolean okInt = controlador.cambiarIntervaloDaemon(pidInt, nuevo);
                    if (okInt) System.out.println("Intervalo del daemon " + pidInt + " cambiado a " + nuevo + "s.");
                    else System.out.println("No se pudo cambiar (PID no existe o no es daemon).");
                    break;
                case 12:
                    controlador.ejecutarTodos();
                    System.out.println("Se ejecutaron (simulación) todos los procesos no terminados.");
                    break;
                case 0:
                    System.out.println("Saliendo... adiós.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }

        scanner.close();
    }

    private static int leerEntero(Scanner scanner){
        while (!scanner.hasNextInt()) {
            System.out.print("Entrada inválida. Ingrese un número: ");
            scanner.next();
        }
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }
}
