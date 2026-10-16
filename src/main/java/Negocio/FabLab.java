package Negocio;

public class FabLab {
    
    
    private Laboratorio[] myLaboratorio;
    private Curso[] myCursos;
    private Persona[] myPersonas; // Instructores y participantes
    private Inscripcion[] myInscripciones;
    
    // contadores
    
    private int numLaboratorios;
    private int numCursos;
    private int numPersonas;
    private int numInscripciones;

    public FabLab(){
        this.myLaboratorio = new Laboratorio[5]; // Son 5 laboratorios fijos
        this.myCursos = new Curso[50];
        this.myPersonas = new Persona[100]; // Valores por default establecidos para arrancar el programa 
        this.myInscripciones = new Inscripcion[500];
        this.numLaboratorios = 0;
        this.numCursos = 0;
        this.numPersonas = 0;
        this.numInscripciones = 0;
    }
    
    public Laboratorio[] getMyLaboratorio() {
        return myLaboratorio;
    }

    public void setMyLaboratorio(Laboratorio[] myLaboratorio) {
        this.myLaboratorio = myLaboratorio;
    }

    public Curso[] getMyCursos() {
        return myCursos;
    }

    public void setMyCursos(Curso[] myCursos) {
        this.myCursos = myCursos;
    }

    public Persona[] getMyPersonas() {
        return myPersonas;
    }

    public void setMyPersonas(Persona[] myPersonas) {
        this.myPersonas = myPersonas;
    }

    public Inscripcion[] getMyInscripciones() {
        return myInscripciones;
    }

    public void setMyInscripciones(Inscripcion[] myInscripciones) {
        this.myInscripciones = myInscripciones;
    }

    // Requerimientos funcionales
    
    // Crear curso
    
    public String crearNuevoCurso(String nombre, String areaTecnologica, String codigo, String codLab, int cupos,
            String fechaIni, String fechaFin, String horarioIni, String horarioFin, String poblacionObj,
            String entidadSolicitante, String idInstructor){
        return ""; // MENSAJE DE ERROR O SI EL CURSO SE CREO CON EXITO
    }
    
    
    // *** El laboratorio existe, está DISPONIBLE y corresponde al área del curso ***
    
    private boolean verificarLabDisp(Laboratorio myLab){  // verificar si el laboratorio esta disponible - trabajarlo con un switch
        return false;
    }
    
    private Laboratorio buscarLaboratorio(String codLab){ // Buscar si existe o no existe el laboratorio
        return null;
    }
    
    private boolean verificarAreaLab(Laboratorio myLab, String areaCurso){ // se compara el area tecnologica entre el curso y el laboratorio
        return false;
    }

    // El cupo no supera la capacidad del laboratorio
    
    private boolean verificarCapacidad(Laboratorio myLab, int cupos){
        return false;
    }
    
    // No existe cruce de fecha y horario con otro curso del mismo laboratorio.
    
    private boolean verificarCruceEnLaboratorio(Laboratorio myLab, String fechaIni, String fechaFin,
            String horarioIni, String horarioFin){
        return false;
    }
    
    // El instructor no tiene otro curso asignado en el mismo horario

    private Persona buscarPersona(String id){
        return null;
    }
    
    private boolean verificarCruceInstructor(Instructor myInstructor, String fechaIni, String fechaFin,
            String horarioIni, String horarioFin){
        return false;
    }
    
    // Código único del curso
    
    private Curso buscarCurso(String codigo){
        return null;
    }
    
    
    
    
}
