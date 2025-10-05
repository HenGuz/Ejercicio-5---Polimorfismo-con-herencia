/**
 * Autor: Henry Guzmán
 * Fecha: 03/10/2025
 * Descripción: Ejercicio No. 5 - Poliformismo con Herencia
 * Curso: Programación orientada a objetos
 */

public abstract class Proceso{
    /**
     *Atributos
     */
    protected int pid;
    protected String nombre;
    protected String estado;

    /**
     * Constructores
     */
    public Proceso(){
        this.pid = 0;
        this.nombre = "";
        this.estado = "";
    }

    public Proceso(int pid, String nombre){
        this.pid = pid;
        this.nombre = nombre;
        this.estado = "Listo";
    }

    /**
     * Getters y setters
     */
    public int getPid(){
        return pid;
    }
    public void setPid(int pid){
        this.pid = pid;
    }

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getEstado(){
        return estado;
    }

    public void setEstado(String estado){
        this.estado = estado;
    }

    /**
     * Ejecuta la lógica específica del proceso (implementación polimórfica).
     * No devuelve valor.
     */
    public abstract void ejecutar();

    /**
     * Suspende el proceso si no está terminado.
     * No devuelve valor.
     */
    public void suspender(){
        if (!"Terminado".equals(this.estado)){
            this.estado = "Suspendido";
        }
    }

    /**
     * Marca el proceso como terminado.
     * No devuelve valor.
     */
    public void terminar(){
        this.estado = "Terminado";
    }

    @Override
    public String toString(){
        return String.format("PID: %d - Nombre: %s - Estado: %s", pid, nombre, estado);
    }

    @Override
    public boolean equals(Object o){
        if (o == null || !(o instanceof Proceso)) return false;
        Proceso p = (Proceso) o;
        return this.pid == p.pid;
    }
}
