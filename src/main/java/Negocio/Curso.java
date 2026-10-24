package Negocio;
import java.util.*;

public class Curso {
    
    private String nombre;
    private String areaTecnologica;
    private String codigo;
    private int cupos; //Participantes maximos que pueden entrar
    private String fechaIni; 
    private String fechaFin; 
    private String horarioIni; 
    private String horarioFin; 
    private String poblacionObj; //Poblacion objetivo
    private String entidadSolicitante;
    private String estado; // programado, inscripciones abiertas, en formación, finalizado o cancelado
    private Instructor myInstructor;
    private Laboratorio myLaboratorio;
    private HashSet<Inscripcion> myInscripciones;
    
    public Curso(String nombre, String areaTecnologica, String codigo, Laboratorio myLaboratorio, int cupos,
            String fechaIni, String fechaFin, String horarioIni, String horarioFin, String poblacionObj,
            String entidadSolicitante, Instructor myInstructor) {
        this.nombre = nombre;
        this.areaTecnologica = areaTecnologica;
        this.codigo = codigo;
        this.myLaboratorio = myLaboratorio;
        this.cupos = cupos;
        this.fechaIni = fechaIni;
        this.fechaFin = fechaFin;
        this.horarioIni = horarioIni;
        this.horarioFin = horarioFin;
        this.poblacionObj = poblacionObj;
        this.entidadSolicitante = entidadSolicitante;
        this.estado = "Programado"; // No se recibe un estado, al crear un nuevo curso el estado por default es "Programado"
        this.myInstructor = myInstructor;
        this.myInscripciones = new HashSet<>(); // Al crear un nuevo curso, este no tiene inscripciones
    }
    
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAreaTecnologica() {
        return areaTecnologica;
    }

    public void setAreaTecnologica(String areaTecnologica) {
        this.areaTecnologica = areaTecnologica;
    }

    public Laboratorio getMyLaboratorio() {
        return myLaboratorio;
    }

    public void setMyLaboratorio(Laboratorio myLaboratorio) {
        this.myLaboratorio = myLaboratorio;
    }

    public int getCupos() {
        return cupos;
    }

    public void setCupos(int cupos) {
        this.cupos = cupos;
    }

    public String getFechaIni() {
        return fechaIni;
    }

    public void setFechaIni(String fechaIni) {
        this.fechaIni = fechaIni;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getHorarioIni() {
        return horarioIni;
    }

    public void setHorarioIni(String horarioIni) {
        this.horarioIni = horarioIni;
    }

    public String getHorarioFin() {
        return horarioFin;
    }

    public void setHorarioFin(String horarioFin) {
        this.horarioFin = horarioFin;
    }

    public String getPoblacionObj() {
        return poblacionObj;
    }

    public void setPoblacionObj(String poblacionObj) {
        this.poblacionObj = poblacionObj;
    }

    public String getEntidadSolicitante() {
        return entidadSolicitante;
    }

    public void setEntidadSolicitante(String entidadSolicitante) {
        this.entidadSolicitante = entidadSolicitante;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Instructor getMyInstructor() {
        return myInstructor;
    }

    public void setMyInstructor(Instructor myInstructor) {
        this.myInstructor = myInstructor;
    }

    public HashSet<Inscripcion> getMyInscripciones() {
        return myInscripciones;
    }

    public void setMyInscripciones(HashSet<Inscripcion> myInscripciones) {
        this.myInscripciones = myInscripciones;
    }

    // metodos
    
    public int darCuposDisponibles(){ // Calcula y devuelve cuántos cupos quedan libres (cupos máximos - inscritos actuales)
        return 0;
    }
    
    public boolean verificarCruceConHorario(String fechaIni, String fechaFin,
            String horarioIni, String horarioFin) { // Verifica si este curso se cruza en fechas y horario con el rango recibido
        return false;
    }
    
    public boolean verificarPersonaInscrita(String idPersona) { // Verifica si una persona (por su id) ya está inscrita en este curso
        return false;
    }
    
    public boolean agregarInscripcion(Inscripcion myInscripcion) { // Agrega una inscripción al conjunto del curso
        return false; // devuelve false si ya no hay cupo
    }
    
    public int getNumInscritos(){
        return myInscripciones.size();
    }
    
    public int hashCode(){
        return this.codigo.hashCode();
    }
    
    public boolean equals(Object obj){
        
        Curso myC = (Curso) obj;
        
        if(this.codigo.equals(myC.getCodigo())){
            return true;
        }
        
        return false;
    }
    
}
