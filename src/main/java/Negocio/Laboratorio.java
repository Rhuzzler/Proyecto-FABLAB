package Negocio;

public class Laboratorio {

    private String codigo;
    private String nombre;
    private String tipoLab;
    private int capacidadMax;
    private Recurso[] myRecursos;
    private int numRecursos; // contador
    private String estado; // Disponible, Ocupado o Mantenimiento

    public Laboratorio(String codigo, String nombre, String tipoLab, int capacidadMax) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipoLab = tipoLab;
        this.capacidadMax = capacidadMax;
        this.myRecursos = new Recurso[10]; // capacidad para guardar hasta 10 recursos por laboratorio (decisión personal al notar que el laboratorio con mas recursos cuenta con 5)
        this.numRecursos = 0;
        this.estado = "Disponible"; // todos inician disponibles
    }

    public String getCodigo(){
        return codigo;
    }

    public void setCodigo(String codigo){
        this.codigo = codigo;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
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

    public Recurso[] getMyRecursos(){
        return myRecursos;
    }

    public int getNumRecursos(){
        return numRecursos;
    }

    public String getEstado(){
        return estado;
    }

    public void setEstado(String estado){
        this.estado = estado;
    }

    // métodos

    // Agrega un recurso al inventario del laboratorio, devuelve false si no hay espacio
    public boolean agregarRecurso(Recurso myRecurso){
        return false;
    }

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
}
