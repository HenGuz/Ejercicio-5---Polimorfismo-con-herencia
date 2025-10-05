/**
 * Autor: Henry Guzmán
 * Fecha: 03/10/2025
 * Descripción: Ejercicio No. 5 - Poliformismo con Herencia
 * Curso: Programación orientada a objetos
 */

public class ProcesoCPU extends Proceso{
    /**
     *Atributos
     */
    private int usoCPU;
    private int tiempoEjecucion;
    private String tipoCalculo;

    /**
     *Constructores
     */
    public ProcesoCPU(){
        super();
        this.usoCPU = 0;
        this.tiempoEjecucion = 0;
        this.tipoCalculo = "";
    }

    public ProcesoCPU(int pid, String nombre, int usoCPU, int tiempoEjecucion, String tipoCalculo){
        super(pid, nombre);
        this.usoCPU = Math.max(0, Math.min(100, usoCPU));
        this.tiempoEjecucion = Math.max(0, tiempoEjecucion);
        this.tipoCalculo = tipoCalculo;
    }

    /**
     *Getters y setters
     */
    public int getUsoCPU(){
        return usoCPU;
    }
    public void setUsoCPU(int usoCPU){
        this.usoCPU = Math.max(0, Math.min(100, usoCPU));
    }

    public int getTiempoEjecucion(){
        return tiempoEjecucion;
    }
    public void setTiempoEjecucion(int tiempoEjecucion){
        this.tiempoEjecucion = Math.max(0, tiempoEjecucion);
    }

    public String getTipoCalculo(){
        return tipoCalculo;
    }
    public void setTipoCalculo(String tipoCalculo){
        this.tipoCalculo = tipoCalculo;
    }

    /**
     * Simula la ejecución del proceso CPU cambiando su estado.
     * No devuelve valor.
     */
    @Override
    public void ejecutar(){
        if (!"Terminado".equals(this.estado)){
            this.estado = "Ejecutando";
            this.estado = "Listo";
        }
    }

    /**
     * Intenta optimizar el uso de CPU reduciéndolo.
     * No devuelve valor.
     */
    public void optimizar(){
        if (usoCPU > 10) {
            usoCPU -= 10;
        } else {
            usoCPU = Math.max(0, usoCPU - 1);
        }
    }

    @Override
    public String toString(){
        return super.toString()
            + String.format(" - Tipo: CPU - UsoCPU: %d%% - TiempoEst: %ds - Cálculo: %s",
                usoCPU, tiempoEjecucion, tipoCalculo);
    }
}
