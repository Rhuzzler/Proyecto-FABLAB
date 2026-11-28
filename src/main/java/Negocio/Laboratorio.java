package Negocio;
import java.util.*;

public class Laboratorio{

    private String codigo;
    private String tipoLab; //Nombre del laboratorio
    private int capacidadMax;
    private ArrayList<Recurso> myRecursos;
    private String estado; // Disponible, Ocupado o Mantenimiento

    public Laboratorio(String codigo, String tipoLab, int capacidadMax, ArrayList<Recurso> sub){
        this.codigo = codigo;
        this.tipoLab = tipoLab;
        this.capacidadMax = capacidadMax;
        this.myRecursos = sub;
        this.estado = "Disponible"; // todos inician disponibles
    }

    public String getCodigo(){
        return codigo;
    }

    public void setCodigo(String codigo){
        this.codigo = codigo;
    }

    public String getTipoLab(){
        return tipoLab;
    }

    public void setTipoLab(String tipoLab){
        this.tipoLab = tipoLab;
    }

    public int getCapacidadMax(){
        return capacidadMax;
    }

    public void setCapacidadMax(int capacidadMax){
        this.capacidadMax = capacidadMax;
    }

    public String getEstado(){
        return estado;
    }

    public void setEstado(String estado){
        this.estado = estado;
    }

    // métodos
    
    public boolean verificarDisponible(){
        return this.estado.equals("Disponible");
    }
    
    public String listarRecParaCurso(){
        String cad = "";
        
        for(Recurso myR : this.myRecursos){
            if(myR.getCantidades()[0] > 0){ // solo los que todavia tienen unidades disponibles
                cad += myR.getIdentificacion() + " - " + myR.getDescripcion() + " - " +
                    myR.getTipoRecurso() + " - " + myR.getCantidades()[0] + "/";
            }
        }
        
        return cad;
    }
    
    public String listarRecursosLab(){  
        String cad = "";
        
        for(int i = 0; i < this.myRecursos.size(); i++){
            cad += this.myRecursos.get(i).getIdentificacion() + " || " + this.myRecursos.get(i).getDescripcion() + " || Total: "
                    + this.myRecursos.get(i).calcularTotalCant() + " || Disponibles: " + this.myRecursos.get(i).getCantidades()[0] + "\n";
        }
        
        return cad;
    }
    
    public String listarRecursosLabSustentacion(){
        String cad = "";
        
        for(int i = 0; i < this.myRecursos.size(); i++){
            cad += "CODIGO: " + this.myRecursos.get(i).getIdentificacion() + "   NOMBRE RECURSO: " + this.myRecursos.get(i).getDescripcion() + "   TIPO: "
                    + this.myRecursos.get(i).getTipoRecurso() + "   CANTIDAD: " + this.myRecursos.get(i).getCantidades()[0] +
                    "   PRECIO: $ " + this.myRecursos.get(i).getValorUnitario() + "\n";
        }
        
        return cad;
    }
    
    // Agrega un recurso al inventario del laboratorio, devuelve false si ya existe uno con ese código
    public boolean agregarRecurso(Recurso myRecurso){
        return false;
    }

    // Devuelve la posicion del recurso dentro de la lista del laboratorio, esa posicion es la fila de la matriz "entregas" del curso
    public int buscarPosicionRecurso(String codRecurso){ 
        for(int i = 0; i < this.myRecursos.size(); i++){
            if(this.myRecursos.get(i).getIdentificacion().equals(codRecurso)) return i;
        }
        return -1; // -1 significa que el recurso no existe
    }

    public Recurso buscarRecurso(String codRecurso){
        int pos = this.buscarPosicionRecurso(codRecurso);
        if(pos < 0) return null;
        return this.myRecursos.get(pos);
    }

    // Verifica si la capacidad máxima del laboratorio soporta el cupo recibido
    public boolean verificarCapacidad(int cupos){
        if(this.capacidadMax >= cupos) return true;
        return false;
    }

    // Valor estimado de las afectaciones acumuladas: costo de las unidades dañadas mas el valor de las perdidas
    public double calcularValorAfectaciones(){
        double total = 0;
        for(Recurso myR : this.myRecursos){
            // Cantidades[2] es lo dañado acumulado y Cantidades[3] lo perdido acumulado
            total += myR.calcularCostoDanos(myR.getCantidades()[2]) + myR.calcularValorPerdidas(myR.getCantidades()[3]);
        }
        return total;
    }

    // Informe del inventario: cada recurso con sus cantidades y al final los totales y el valor de las afectaciones
    public String darInventario(){
        String cad = "INVENTARIO - LABORATORIO " + this.tipoLab + "\n\n";
        int totalDanados = 0;
        int totalPerdidos = 0;

        for(Recurso myR : this.myRecursos){
            int[] cant = myR.getCantidades(); // 0 disponible, 1 en uso, 2 dañada, 3 perdida
            cad += myR.getIdentificacion() + " | " + myR.getDescripcion() + " | Total: " + myR.calcularTotalCant() +
                   " | Disponibles: " + cant[0] + " | En uso: " + cant[1] +
                   " | Dañados: " + cant[2] + " | Perdidos: " + cant[3] + "\n";
            totalDanados += cant[2];
            totalPerdidos += cant[3];
        }

        // (long) quita los decimales: 450000.0 se muestra como 450000
        return cad + "\nTotal recursos dañados: " + totalDanados +
               "\nTotal recursos perdidos: " + totalPerdidos +
               "\nValor estimado afectaciones: $" + (long) this.calcularValorAfectaciones();
    }
    
    public int getNumRecursos(){
        return myRecursos.size();
    }
    
    //Recursos entregados a un curso
    public String darDescripcionRecurso(int pos){
        return "codigoRecurso: " + this.myRecursos.get(pos).getIdentificacion() + "   Nombre: " + this.myRecursos.get(pos).getDescripcion() +
                "   Tipo: " + this.myRecursos.get(pos).getTipoRecurso();
    }
    
    public String darRecursosDisponibles(int pos){
        return "   Disponibles: " + this.myRecursos.get(pos).getCantidades()[0];
    }
    
    // Devuelve el recurso que esta en esa posicion de la lista (la misma posicion que es la fila de la matriz "entregas" enn curso)
    public Recurso obtenerRecurso(int pos){
        return this.myRecursos.get(pos);
    }
}