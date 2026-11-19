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

    public ArrayList<Recurso> getMyRecursos() {
        return myRecursos;
    }

    public void setMyRecursos(ArrayList<Recurso> myRecursos) {
        this.myRecursos = myRecursos;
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
    
    
    public String listarRecursosLab(){
        
        String cad = "";
        
        for(int i = 0; i < this.myRecursos.size(); i++){
            
            cad += "\n" + this.myRecursos.get(i).getIdentificacion() + " || " + this.myRecursos.get(i).getDescripcion() + " || Total: "
                    + this.myRecursos.get(i).calcularTotalCant() + " || Disponibles: " + this.myRecursos.get(i).getCantidades()[0];
            
        }
        
        return cad;
    }

    // Agrega un recurso al inventario del laboratorio, devuelve false si ya existe uno con ese código
    public boolean agregarRecurso(Recurso myRecurso){
        return false;
    }

    // Remueve un recurso de 
    
    
    
    // Busca un recurso del laboratorio por su código, devuelve null si no existe
    public Recurso buscarRecurso(String codRecurso){
        return null;
    }

    // Verifica si el laboratorio está en estado Disponible
    public boolean verificarDisponible(){
        return false;
    }

    // Verifica si el laboratorio corresponde al área tecnológica recibida
    public boolean verificarArea(String areaCurso){
        return false;
    }

    // Verifica si la capacidad máxima del laboratorio soporta el cupo recibido
    public boolean verificarCapacidad(int cupos){
        return false;
    }

    // Devuelve un texto con los datos del laboratorio y sus recursos (para consultas e informes)
    public String darInventario(){
        return "";
    }

    // Calcula el valor total estimado de daños y pérdidas de los recursos del laboratorio
    public double calcularValorAfectaciones(){
        return 0;
    }
    
    public int getNumRecursos(){
        return myRecursos.size();
    }
    
}
