/*
 * ==================================================================
 *  CALIFICACIÓN PRIMER AVANCE (ESTRUCTURA) - POO 2026-2 - FABLAB UFPS
 * ==================================================================
 *  Estudiantes (códigos): 1152708, 1152703
 *
 *  RÚBRICA (escala 0.0 - 5.0):
 *   C1. Clase contenedora FabLab: colecciones y firmas de servicios RF1-RF7: 0.65 / 0.7
 *        Tiene colecciones de laboratorios, cursos, personas e inscripciones y las firmas de RF1 a
 *        RF7 con parámetros y métodos privados de apoyo. Falta una colección para las entregas de
 *        recursos por curso.
 *   C2. Clases del negocio y atributos según el enunciado: 1.50 / 1.5
 *        Las 5 clases están completas con todos los atributos del enunciado (Recurso con cantidades
 *        y estado, Inscripción con causa de no certificación).
 *   C3. Relaciones OO: herencia, todo/parte, clases de asociación, asociaciones: 1.05 / 1.2
 *        Herencia (0.3), todo/parte Laboratorio-Recurso (0.3), Inscripción (0.1) y Curso con
 *        Laboratorio e Instructor (0.3). Asignación de recursos al curso (0.05): iniciarCurso
 *        recibe códigos y cantidades y verificarRecursosDisponibles revisa el laboratorio, pero
 *        ninguna clase guarda qué se le entregó a cada curso.
 *   C4. Encapsulamiento, constructores y buenas prácticas: 0.40 / 0.6
 *        Atributos privados y constructores con valores iniciales correctos. Pero los getters
 *        devuelven las colecciones internas, hay setters que las reemplazan, y los setters de
 *        cantidades saltan las operaciones controladas.
 *   C5. Capa de presentación (Swing) con estructura visual y conectada al negocio sin lógica: 0.70 / 1.0
 *        Hay formularios con campos para inventario, programar curso, inscripciones,
 *        iniciar/cerrar/conciliar, resultados e informes (0.6). El menú principal tiene botones
 *        pero no abre las ventanas (0.1). Ninguna ventana crea ni recibe FabLab (0).
 *
 *  NOTA FINAL: 4.3 / 5.0
 *
 *  OBSERVACIONES / POR MEJORAR:
 *   - RECURSOS ASIGNADOS AL CURSO: falta. iniciarCurso recibe codRecursos[] y cantidades[] y
 *     verificarRecursosDisponibles revisa el laboratorio, pero después de entregar no queda
 *     guardado en ningún objeto qué se le dio a ese curso. Por qué está mal: en RF5 hay que
 *     comprobar que lo entregado = bueno + dañado + perdido. Si no se guardó lo entregado a cada
 *     curso, no hay con qué comparar. Además, si dos cursos usan el mismo recurso en momentos
 *     distintos, no se sabe cuánto tiene cada uno. Cómo debe ser: una clase (ej. EntregaRecurso)
 *     con el Curso, el Recurso del laboratorio del curso y las cantidades entregada, buena, dañada
 *     y perdida, y que el Curso tenga su colección de entregas.
 *   ++ HERENCIA: está bien planteada, pero Instructor no tiene nada propio. Por qué importa: la
 *     regla 'un instructor no puede tener dos cursos a la misma hora' es responsabilidad del
 *     instructor, así que debería tener sus cursos asignados o un método para verificar
 *     disponibilidad. Si no, la clase hija no aporta nada.
 *   ++ INSCRIPCIONES DUPLICADAS: están en FabLab (myInscripciones) y también en cada Curso. Por qué
 *     está mal: al inscribir hay que agregar en los dos lados, y si se olvida uno la información
 *     queda inconsistente (el informe del curso dice una cosa y FabLab otra). Definir una sola
 *     fuente, preferiblemente el Curso.
 *   ++ ENCAPSULAMIENTO: getMyRecursos(), getMyCursos() y getMyInscripciones() devuelven la colección
 *     real, y existen setMyRecursos() y setMyInscripciones(). Por qué está mal: desde una ventana
 *     se podría hacer lab.getMyRecursos().clear() o reemplazar toda la lista sin pasar por ninguna
 *     validación. Lo mismo pasa con los setters de cantidades: se podría poner disponibles=100 sin
 *     usar entregarUnidades/conciliarUnidades. Cómo debe ser: sin setters de colecciones ni de
 *     cantidades, y métodos como buscarRecurso/agregarRecurso en vez de devolver la colección.
 *   ++ VENTANAS: tienen buena estructura visual, pero el menú principal no abre las otras ventanas y
 *     ninguna ventana crea ni recibe el objeto FabLab. La principal debe crear FabLab y pasárselo a
 *     cada ventana que abra.
 *   ++ ANOTACIÓN (no afecta la nota): corregir el nombre 'FomrInventario'.
 * ==================================================================
 */
package Negocio;
import java.util.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class FabLab {
    private static final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private ArrayList <Laboratorio> myLaboratorios;
    private HashSet <Curso> myCursos;
    private HashSet <Persona> myInstructores; // Instructores
    private ArrayList <Recurso> myRecursos;
    private int contadorC; // contador para los cursos

    public FabLab() {
        this.myLaboratorios = new ArrayList<>(5); // 5 laboratorios fijos
        this.myCursos = new HashSet<>();
        this.myInstructores = new HashSet<>();
        this.myRecursos = new ArrayList<>();
        this.contadorC = 0;
        this.crearRecursosIniciales();
        this.iniciarLaboratorios();
        this.crearInstructoresIniciales();
    }

    // Requerimientos funcionales
    
    // Iniciar fablab - Rf 1
    
    private void iniciarLaboratorios(){
        ArrayList <Recurso> sub = new ArrayList<>(this.myRecursos.subList(0, 3));
        this.myLaboratorios.add(new Laboratorio("L01", "Drones", 20, sub));
        
        sub = new ArrayList<>(this.myRecursos.subList(3, 5));
        this.myLaboratorios.add(new Laboratorio("L02", "Realidad Aumentada", 18, sub));
        
        sub = new ArrayList<>(this.myRecursos.subList(5, 7));
        this.myLaboratorios.add(new Laboratorio("L03", "Impresión 3D", 15, sub));
        
        sub = new ArrayList<>(this.myRecursos.subList(7, 10));
        this.myLaboratorios.add(new Laboratorio("L04", "Internet de las cosas (IoT)", 24, sub));
        
        sub = new ArrayList<>(this.myRecursos.subList(10, 15));
        this.myLaboratorios.add(new Laboratorio("L05", "Contenidos Digitales", 20, sub));
    }
    
    private void crearRecursosIniciales(){
        this.myRecursos.add(new Recurso("DR - 01", "Drone de formacion", "EQUIPO", 6, 1500000));
        this.myRecursos.add(new Recurso("DR - 02", "Control remoto", "EQUIPO", 6, 350000));
        this.myRecursos.add(new Recurso("DR - 03", "Bateria recargable", "EQUIPO", 12, 450000));
        
        this.myRecursos.add(new Recurso("RA - 01", "Visor de realidad aumentada", "EQUIPO", 10, 1800000));
        this.myRecursos.add(new Recurso("RA - 02", "Tablet de apoyo", "EQUIPO", 10, 900000));
        
        this.myRecursos.add(new Recurso("I3 - 01", "Impresora 3D", "EQUIPO", 6, 2800000));
        this.myRecursos.add(new Recurso("I3 - 02", "Filamento PLA (Unidad académica)", "MATERIAL", 20, 90000));
        
        this.myRecursos.add(new Recurso("IO - 01", "Kit Arduino", "EQUIPO", 20, 180000));
        this.myRecursos.add(new Recurso("IO - 02", "Kit de Sensores", "EQUIPO", 20, 120000));
        this.myRecursos.add(new Recurso("IO - 03", "Protoboard", "EQUIPO", 20, 20000));
        
        this.myRecursos.add(new Recurso("CD - 01", "Camara Digital", "EQUIPO", 6, 3200000));
        this.myRecursos.add(new Recurso("CD - 02", "Micrófono Inalámbrico", "EQUIPO", 8, 650000));
        this.myRecursos.add(new Recurso("CD - 03", "Kit de Iluminacion LED", "EQUIPO", 6, 750000));
        this.myRecursos.add(new Recurso("CD - 04", "Trípode para Camara", "EQUIPO", 6, 280000));
        this.myRecursos.add(new Recurso("CD - 05", "Tableta Digitalizadora", "EQUIPO", 10, 550000));
    }
    
    private void crearInstructoresIniciales(){
        this.myInstructores.add(new Persona("1152727", "Juan Espitia", "juansebastianesse@ufps.edu.co", "+57 318 8047252", "Instructor"));
        this.myInstructores.add(new Persona("1152710", "Edwin Pinzon", "edwineduardopb@ufps.edu.co", "+57 322 9730641", "Instructor"));
        this.myInstructores.add(new Persona("1152719", "Juan Villamizar", "juanmanuelvs@ufps.edu.co", "+57 315 5409843", "Instructor"));
    }
 
    public String consultarLaboratorio(String codLab){
        
        Laboratorio myLab = this.buscarLaboratorio(codLab);
        String cad = "";
        
        if(myLab != null){
            cad = "Laboratorio: " + myLab.getTipoLab() + "\nCapacidad: " + myLab.getCapacidadMax() + "  Estado: " + myLab.getEstado() + 
                        "\nRECURSOS" + myLab.listarRecursosLab();
        }
        else{
            cad = "No se encontro laboratorio con el codigo ingresado";
        }
        
        return cad;    
    }
    
    public String listarComboLab(){
        String cad = "";
        
        for(int i = 0; i < this.myLaboratorios.size(); i++){
            if(this.myLaboratorios.get(i).getEstado().equals("Disponible")){
                cad += this.myLaboratorios.get(i).getCodigo() + " - " + this.myLaboratorios.get(i).getTipoLab() + "/";
            }
        }
        return cad;
    }
    
    public String listarComboArea(){
        String cad = "";
        
        for(int i = 0; i < this.myLaboratorios.size(); i++){
            cad += this.myLaboratorios.get(i).getTipoLab() + "/";
        }
        
        return cad;
    }
    
    
    private Laboratorio buscarLaboratorio(String codLab){
        
        Laboratorio myLab = null;
        
        for(int i = 0; i < this.myLaboratorios.size(); i++ ){
            if(this.myLaboratorios.get(i).getCodigo().equals(codLab)){
                myLab = this.myLaboratorios.get(i);
                break;
            }
        }
        
        return myLab;
    }
    
    
    // Crear curso
    
    public String crearNuevoCurso(String nombre, String areaTecnologica, String codLab, int cupos,
            String fechaIni, String fechaFin, String horarioIni, String horarioFin, String poblacionObj,
            String entidadSolicitante, String idInstructor){
        
        
        Persona myIns = this.buscarPersona(idInstructor);
        Laboratorio myLab = this.buscarLaboratorio(codLab);
        
        if(verificarCruceEnLaboratorio(myLab, fechaIni, fechaFin, horarioIni, horarioFin)) return "El curso cruza su horario con otro curso"; 
        if(!verificarCapacidad(myLab, cupos)) return "La cantidad de cupos del curso supera la cantidad maxima de cupos del laboratorio";
        if(verificarCruceInstructor(myIns, fechaIni, fechaFin, horarioIni, horarioFin)) return "El instructor no se encuentra disponible en el horario establecido";
        
        String codCurso = this.generarNuevoCodigoC();
        Curso myCurso = new Curso(nombre, areaTecnologica, codCurso, myLab, cupos,
                fechaIni, fechaFin, horarioIni, horarioFin, poblacionObj, entidadSolicitante, myIns);
        
        this.myCursos.add(myCurso);
        
        return listarDatosCurso(myCurso);
    }
    
    private String listarDatosCurso(Curso myC){
        return "CURSO PROGRAMADO\nCodigo: " + myC.getCodigo() + "\nNombre: " + myC.getNombre() +
                "\nLaboratorio: " + myC.getMyLaboratorio().getCodigo() + " - " + myC.getMyLaboratorio().getTipoLab() +
                "\nInstructor: " + myC.getMyInstructor().getIdentificacion() + " - " + myC.getMyInstructor().getNombre() +
                "\nFecha: " + myC.getFechaIni() +  " al " + myC.getFechaFin() +
                "\nHorario: " + myC.getHorarioIni() + " - " + myC.getHorarioFin() +
                "\nCupo maximo: " + myC.getCupos() +
                "\nPoblacion objetivo: " + myC.getPoblacionObj() +
                "\nEstado: " + myC.getEstado();
    }
    
    // Buscar si el curso ya existe
    private Curso buscarCurso(String codCurso){
        
        for(Curso myC : this.myCursos){
            
            if(myC.getCodigo().equals(codCurso)){
                return myC;
            }
            
        }
        return null;
    }
    
    // El cupo no supera la capacidad del laboratorio
    
    private boolean verificarCapacidad(Laboratorio myLab, int cupos){
        if(myLab.getCapacidadMax() >= cupos) return true;
        return false;
    }
    
    // No existe cruce de fecha y horario con otro curso del mismo laboratorio.
    
    private boolean verificarCruceEnLaboratorio(Laboratorio myLab, String fechaIni, String fechaFin,
            String horarioIni, String horarioFin){
        
        for(Curso myC : this.myCursos){
            
            if(myC.getMyLaboratorio().getCodigo().equals(myLab.getCodigo())
                    && verificarCruceConCurso(myC, fechaIni, fechaFin, horarioIni, horarioFin)){
                return true;
            }
        }
        return false;
    }
    
    // Compara un curso existente contra las fechas y horarios del curso nuevo
    private boolean verificarCruceConCurso(Curso myC, String fechaIni, String fechaFin,
            String horarioIni, String horarioFin){

        LocalDate fechaIniNuevo = LocalDate.parse(fechaIni, formato);
        LocalDate fechaFinNuevo = LocalDate.parse(fechaFin, formato);
        LocalTime horIniNuevo = LocalTime.parse(horarioIni);
        LocalTime horFinNuevo = LocalTime.parse(horarioFin);

        LocalDate fechaIniC = LocalDate.parse(myC.getFechaIni(), formato);
        LocalDate fechaFinC = LocalDate.parse(myC.getFechaFin(), formato);
        LocalTime horIniC = LocalTime.parse(myC.getHorarioIni());
        LocalTime horFinC = LocalTime.parse(myC.getHorarioFin());
        
        //!after es equivalente a un <=  // mientras que before solo es < estricto
        boolean cruzaFecha = !fechaIniNuevo.isAfter(fechaFinC) && !fechaIniC.isAfter(fechaFinNuevo);
        boolean cruzaHorario = horIniNuevo.isBefore(horFinC) && horIniC.isBefore(horFinNuevo);

        return cruzaFecha && cruzaHorario; // true -> existe un cruce
    }
    
    
    
    // El instructor no tiene otro curso asignado en el mismo horario

    private Persona buscarPersona(String id){
        
        for(Persona myIns : this.myInstructores){
            if(myIns.getIdentificacion().equals(id)) return myIns;
        }
        
        return null;
    }
    
    public String listarInstructores(String fechaIni, String fechaFin,
            String horarioIni, String horarioFin){
        
        String cad = "";
        
        for(Persona myIns : this.myInstructores){
            if(!this.verificarCruceInstructor(myIns, fechaIni, fechaFin, horarioIni, horarioFin)){
                cad += myIns.getIdentificacion() + " - " + myIns.getNombre() + "/";
            }
        }
        
        return cad;
    }
    
    private boolean verificarCruceInstructor(Persona instructor, String fechaIni, String fechaFin,
            String horarioIni, String horarioFin){

        for(Curso myC : this.myCursos){
            if(myC.getMyInstructor().equals(instructor)
                    && this.verificarCruceConCurso(myC, fechaIni, fechaFin, horarioIni, horarioFin)){
                return true; // -> Si hay un cruce
            }
        }
        return false;
    }
    
    //  Cear el codigo para cada curso nuevo
    private String generarNuevoCodigoC(){
        this.contadorC++;
        
        return String.format("C%03d", this.contadorC);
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