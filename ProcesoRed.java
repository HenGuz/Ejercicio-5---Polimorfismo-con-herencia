import java.util.ArrayList;

public class ProcesoRed extends Proceso{
    private String protocolo;
    private String direccion;
    private int puerto;
    private int anchoBanda;
    
    public ProcesoRed(){
        super();
        this.protocolo = "";
        this.direccion = "";
        this.puerto = 0;
        this.anchoBanda = 0;
    }

    public ProcesoRed(int pid, String nombre, String protocolo, String direccion, int puerto, int anchoBanda){
        super(pid, nombre);
        this.protocolo = protocolo;
        this.direccion = direccion;
        this.puerto = puerto;
        this.anchoBanda = anchoBanda;
    }
    
    @Override
    public ArrayList<String> ejecutar(){
        this.estado = "Ejecutando";
        ArrayList<String> resultado = new ArrayList<>();
        resultado.add(" EJECUTANDO PROCESO DE RED");
        resultado.add(" PID: " + pid);
        resultado.add(" Nombre: " + nombre);
        resultado.add(" Protocolo: " + protocolo);
        resultado.add(" Dirección: " + direccion + ":" + puerto);
        resultado.add(" Ancho de Banda: " + anchoBanda + " Mbps");
        resultado.add(" Estableciendo conexión de red...");
        resultado.add(" Comunicación de red establecida");
        this.estado = "Completado";
        return resultado;
    }
    
    public String transferirDatos(){
        return "Proceso " + nombre + " transfiriendo datos a " + direccion + ":" + puerto;
    }
    
    @Override
    public String toString(){
        return super.toString() + " - Red - " + protocolo + " - " + direccion + ":" + puerto;
    }
}