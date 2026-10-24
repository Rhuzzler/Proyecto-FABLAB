package Negocio;

public class Recurso {

    private String identificacion;
    private String descripcion;
    private String tipoRecurso; // Equipo o Material
    private double valorUnitario;
    private int cantTotal;
    private int cantDisponible;
    private int cantEnUso;
    private int cantDanada;
    private int cantPerdida;
    private String estado; // Disponible, En uso, Danado, Fuera de servicio

    public Recurso(String identificacion, String descripcion, String tipoRecurso,
            int cantTotal, double valorUnitario){
        this.identificacion = identificacion;
        this.descripcion = descripcion;
        this.tipoRecurso = tipoRecurso;
        this.cantTotal = cantTotal;
        this.valorUnitario = valorUnitario;
        this.cantDisponible = cantTotal; // al iniciar, toda la existencia está disponible
        this.cantEnUso = 0;
        this.cantDanada = 0;
        this.cantPerdida = 0;
        this.estado = "Disponible";
    }

    public String getIdentificacion(){
        return identificacion;
    }

    public void setIdentificacion(String identificacion){
        this.identificacion = identificacion;
    }

    public String getDescripcion(){
        return descripcion;
    }

    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public String getTipoRecurso(){
        return tipoRecurso;
    }

    public void setTipoRecurso(String tipoRecurso){
        this.tipoRecurso = tipoRecurso;
    }

    public double getValorUnitario(){
        return valorUnitario;
    }

    public void setValorUnitario(double valorUnitario){
        this.valorUnitario = valorUnitario;
    }

    public int getCantTotal(){
        return cantTotal;
    }

    public int getCantDisponible(){
        return cantDisponible;
    }

    public int getCantEnUso(){
        return cantEnUso;
    }

    public int getCantDanada(){
        return cantDanada;
    }

    public int getCantPerdida(){
        return cantPerdida;
    }

    public String getEstado(){
        return estado;
    }

    public void setEstado(String estado){
        this.estado = estado;
    }
    
    // metodos
    
    // Verifica si hay al menos la cantidad solicitada disponible
    public boolean verificarDisponibilidad(int cantidad){
        return false;
    }

    // Entrega unidades: disminuye la cantidad disponible y aumenta la cantidad en uso
    public boolean entregarUnidades(int cantidad){
        return false;
    }

    // Concilia la devolución: actualiza disponibles, dañadas y perdidas según lo devuelto
    public boolean conciliarUnidades(int buenas, int danadas, int perdidas){
        return false;
    }

    // Calcula el costo estimado de las unidades dañadas (30% del valor unitario por unidad)
    public double calcularCostoDanos(){
        return 0;
    }

    // Calcula el valor de las unidades perdidas (cantidad perdida por valor unitario)
    public double calcularValorPerdidas(){
        return 0;
    }
    
    public int hashCode(){
        return this.identificacion.hashCode();
    }
    
    public boolean equals(Object obj){
        
        Recurso myR = (Recurso) obj;
        
        if(this.identificacion.equals(myR.getIdentificacion())){
            return true;
        }
        
        return false;
    }
    
}
