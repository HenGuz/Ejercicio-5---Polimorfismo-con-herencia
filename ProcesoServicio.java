import java.util.ArrayList;

public class ProcesoServicio extends Proceso{
    private String recurso;
    private String tipoServicio;
    private int tiempoRespuesta;
    
    public ProcesoServicio(){
        super();
        this.recurso = "";
        this.tipoServicio = "";
        this.tiempoRespuesta = 0;
    }

    public ProcesoServicio(int pid, String nombre, String recurso, String tipoServicio, int tiempoRespuesta){
        super(pid, nombre);
        this.recurso = recurso;
        this.tipoServicio = tipoServicio;
        this.tiempoRespuesta = tiempoRespuesta;
    }
    
    @Override
    public ArrayList<String> ejecutar() {
        this.estado = "Ejecutando";
        ArrayList<String> resultado = new ArrayList<>();
        resultado.add(" Ejecutando proceso de servicio");
        resultado.add(" PID: " + pid);
        resultado.add(" Nombre: " + nombre);
        resultado.add(" Recurso: " + recurso);
        resultado.add(" Tipo Servicio: " + tipoServicio);
        resultado.add(" Tiempo Respuesta: " + tiempoRespuesta + " ms");
        resultado.add(" Procesando solicitudes de servicio...");
        resultado.add(" Servicio ejecutado correctamente");
        this.estado = " Completado";
        return resultado;
    }
    
    public String atenderSolicitud() {
        return "Proceso " + nombre + " atendiendo solicitud al recurso: " + recurso;
    }
    
    @Override
    public String toString() {
        return super.toString() + " - Servicio - " + tipoServicio + " - " + recurso;
    }
}