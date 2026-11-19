package Negocio;

public class Recurso {

    private String identificacion;
    private String descripcion;
    private String tipoRecurso; // Equipo o Material
    private double valorUnitario;
    private int[] Cantidades; // 0 -> cantDisponible // 1 -> cantUso // 2 -> CantDañada // 3 -> cantPerdida
    private String estado; // Disponible, En uso, Danado, Fuera de servicio

    public Recurso(String identificacion, String descripcion, String tipoRecurso,
            int cantTotal, double valorUnitario){
        this.identificacion = identificacion;
        this.descripcion = descripcion;
        this.tipoRecurso = tipoRecurso;;
        this.valorUnitario = valorUnitario;
        this.Cantidades = new int[4]; // 0 -> cantDisponible // 1 -> cantUso // 2 -> CantDañada // 3 -> cantPerdida
        this.Cantidades[0] = cantTotal;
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

    public int[] getCantidades() {
        return Cantidades;
    }

    public void setCantidades(int[] Cantidades) {
        this.Cantidades = Cantidades;
    }
  
    public String getEstado(){
        return estado;
    }

    public void setEstado(String estado){
        this.estado = estado;
    }
    
    // metodos
    
    //Calcular la cantidad total de este recurso
    public int calcularTotalCant(){
        return this.Cantidades[0] + this.Cantidades[1] + this.Cantidades[2] + this.Cantidades[3];
    }
    
    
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
