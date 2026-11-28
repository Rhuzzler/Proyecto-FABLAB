package Negocio;

public class Recurso {

    private String identificacion; // codigo del recurso
    private String descripcion; // Nombre del recurso
    private String tipoRecurso; // Equipo o Material
    private double valorUnitario;
    private int[] Cantidades; // 0 -> cantDisponible // 1 -> cantUso // 2 -> CantDañada // 3 -> cantPerdida
    private String estado; // Disponible, En uso, Danado, Fuera de servicio

    public Recurso(String identificacion, String descripcion, String tipoRecurso,
            int cantTotal, double valorUnitario){
        this.identificacion = identificacion;
        this.descripcion = descripcion;
        this.tipoRecurso = tipoRecurso;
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
        return cantidad > 0 && this.Cantidades[0] >= cantidad;
    }

    // Entrega unidades: disminuye la cantidad disponible y aumenta la cantidad en uso
    public boolean entregarUnidades(int cantidad){
        if(!this.verificarDisponibilidad(cantidad)) return false;
        this.Cantidades[0] -= cantidad;
        this.Cantidades[1] += cantidad;
        return true;
    }
    
    // Concilia la devolucion: las unidades salen de "en uso" y se reparten en disponibles, dañadas y perdidas
    public boolean conciliarUnidades(int buenas, int danadas, int perdidas){
        int total = buenas + danadas + perdidas;
        if(total > this.Cantidades[1]) return false; // no se puede devolver mas de lo que esta en uso
        this.Cantidades[1] -= total; // ya no estan con el instructor
        this.Cantidades[0] += buenas; // las buenas vuelven a estar disponibles
        this.Cantidades[2] += danadas; // las dañadas quedan identificadas, no se ofrecen a otros cursos
        this.Cantidades[3] += perdidas; // las perdidas no vuelven nunca
        return true;
    }

    // Costo estimado de las unidades dañadas: 30% del valor unitario por cada unidad
    public double calcularCostoDanos(int cantDanadas){
        // se multiplica por 30 y se divide por 100 en vez de usar 0.3 para evitar errores de decimales
        return cantDanadas * this.valorUnitario * 30 / 100;
    }

    // Valor de las unidades perdidas: cantidad perdida por valor unitario
    public double calcularValorPerdidas(int cantPerdidas){
        return cantPerdidas * this.valorUnitario;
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
