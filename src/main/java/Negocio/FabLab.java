package Negocio;

public class FabLab {
    
    
    private Laboratorio[] myLaboratorios;
    private Curso[] myCursos;
    private Persona[] myPersonas; // Instructores y participantes
    private Inscripcion[] myInscripciones;
    
    // contadores
    
    private int numLaboratorios;
    private int numCursos;
    private int numPersonas;
    private int numInscripciones;

    public FabLab(){
        this.myLaboratorios = new Laboratorio[5]; // Son 5 laboratorios fijos
        this.myCursos = new Curso[50];
        this.myPersonas = new Persona[100]; // Valores por default establecidos para arrancar el programa 
        this.myInscripciones = new Inscripcion[500];
        this.numLaboratorios = 0;
        this.numCursos = 0;
        this.numPersonas = 0;
        this.numInscripciones = 0;
    }
    
    public Laboratorio[] getMyLaboratorios() {
        return myLaboratorios;
    }

    public void setMyLaboratorios(Laboratorio[] myLaboratorios) {
        this.myLaboratorios = myLaboratorios;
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
    
    // Iniciar fablab - Rf 1
    
    public void iniciarFablab(){
        
    }
    
    public String consultarLaboratorio(String codLab){
        return "";    
    }
    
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
    
    // Gestionar la inscripción de participantes
    
    public String registrarPersona(String id, String nombre, String correo, String telefono,
            String vinculacion, String entidadProcedencia, String poblacion){
        return "";
    }
    
    public String inscribirParticipante(String idPersona, String codCurso){
        return "";
    }
    
    private boolean verificarCupoDisponible(Curso myCurso){
        return false;
    }
    
    private boolean verificarYaInscrito(Curso myCurso, Persona myPersona){
        return false;
    }
    
    private boolean verificarPoblacionObjetivo(Curso myCurso, Persona myPersona){
        return false;
    }
    
    // Preparar e iniciar un curso
    
    public String iniciarCurso(String codCurso, String[] codRecursos, int[] cantidades){
        return "";
    }
    
    private boolean verificarRecursosDisponibles(Laboratorio myLab, String[] codRecursos, int[] cantidades){
        return false;
    }
    
    // Cerrar el curso y conciliar recursos
    
    public String conciliarRecurso(String codCurso, String codRecurso, int buenos, int danados, int perdidos){
        return "";
    }
    
    private boolean verificarConciliacion(int entregados, int buenos, int danados, int perdidos){
        return false;
    }
    
    public String cerrarCurso(String codCurso){
        return "";
    }
    
    // Finalizar la formación y certificacion
    
    public String registrarResultadoParticipante(String codCurso, String idPersona,
            double asistencia, double notaFinal){
        return "";
    }
    
    private boolean verificarCertificacion(double asistencia, double notaFinal){
        return false;
    }
    
    public String finalizarCurso(String codCurso){
        return "";
    }
    
    // Consultas e informes
    
    public String darInformeCurso(String codCurso){
        return "";
    }
    
    public String darInformeInventarioLaboratorio(String codLab){
        return "";
    }
    
    public String darInformeConsolidado(){
        return "";
    }
    
}
