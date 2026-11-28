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
    private ArrayList <Participante> myParticipantes;
    private int contadorC; // contador para los cursos

    public FabLab() {
        this.myLaboratorios = new ArrayList<>(5); // 5 laboratorios fijos
        this.myCursos = new HashSet<>();
        this.myInstructores = new HashSet<>();
        this.myRecursos = new ArrayList<>();
        this.myParticipantes = new ArrayList<>();
        this.contadorC = 0;
        this.crearRecursosIniciales();
        this.iniciarLaboratorios();
        this.crearInstructoresIniciales();
        this.crearParticipantesIniciales();
        this.crearCursosPrueba();
        this.crearInscripcionesPrueba();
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
        this.myRecursos.add(new Recurso("DR-01", "Drone de formacion", "EQUIPO", 6, 1500000));
        this.myRecursos.add(new Recurso("DR-02", "Control remoto", "EQUIPO", 6, 450000));
        this.myRecursos.add(new Recurso("DR-03", "Bateria recargable", "EQUIPO", 12, 350000));
        
        this.myRecursos.add(new Recurso("RA-01", "Visor de realidad aumentada", "EQUIPO", 10, 1800000));
        this.myRecursos.add(new Recurso("RA-02", "Tablet de apoyo", "EQUIPO", 10, 900000));
        
        this.myRecursos.add(new Recurso("I3-01", "Impresora 3D", "EQUIPO", 6, 2800000));
        this.myRecursos.add(new Recurso("I3-02", "Filamento PLA (Unidad académica)", "MATERIAL", 20, 90000));
        
        this.myRecursos.add(new Recurso("IO-01", "Kit Arduino", "EQUIPO", 20, 180000));
        this.myRecursos.add(new Recurso("IO-02", "Kit de Sensores", "EQUIPO", 20, 120000));
        this.myRecursos.add(new Recurso("IO-03", "Protoboard", "EQUIPO", 20, 30000));
        
        this.myRecursos.add(new Recurso("CD-01", "Camara Digital", "EQUIPO", 6, 3200000));
        this.myRecursos.add(new Recurso("CD-02", "Micrófono Inalámbrico", "EQUIPO", 8, 650000));
        this.myRecursos.add(new Recurso("CD-03", "Kit de Iluminacion LED", "EQUIPO", 6, 750000));
        this.myRecursos.add(new Recurso("CD-04", "Trípode para Camara", "EQUIPO", 6, 280000));
        this.myRecursos.add(new Recurso("CD-05", "Tableta Digitalizadora", "EQUIPO", 10, 550000));
    }
    
    private void crearInstructoresIniciales(){
        this.myInstructores.add(new Persona("1152727", "Juan Espitia", "juansebastianesse@ufps.edu.co", "+57 318 8047252", "Instructor"));
        this.myInstructores.add(new Persona("1152710", "Edwin Pinzon", "edwineduardopb@ufps.edu.co", "+57 322 9730641", "Instructor"));
        this.myInstructores.add(new Persona("1152719", "Juan Villamizar", "juanmanuelvs@ufps.edu.co", "+57 315 5409843", "Instructor"));
    }
    
    private void crearParticipantesIniciales(){
        this.myParticipantes.add(new Participante("Carlos Perez", "1152579", "carlosP@gmail.com", "314 9287746", "Participante", "Vulnerable", "Estudiante ufps"));
        this.myParticipantes.add(new Participante("Freddy Acevedo", "1152286", "FreddyA@gmail.com", "313 3257100", "Participante", "General", "Docente ufps"));
        this.myParticipantes.add(new Participante("Paola Rodriguez", "1152720", "PaolaR@gmail.com", "312 3179928", "Participante", "Empresarial", "Externo", "Nvidia" , true));
    }
    
    // Crea 5 cursos de prueba, uno por laboratorio, sin cruces de horario ni de instructor
    public String crearCursosPrueba(){
        String cad = "";

        cad += this.crearNuevoCurso("Pilotaje Basico de Drones", this.buscarLaboratorio("L01").getTipoLab(), "L01", 20,
                "10/09/2026", "12/09/2026", "08:00", "12:00", "General", "Gobernacion de Norte de Santander", "1152727") + "\n\n";

        cad += this.crearNuevoCurso("Realidad Aumentada para Educacion", this.buscarLaboratorio("L02").getTipoLab(), "L02", 18,
                "14/09/2026", "18/09/2026", "14:00", "18:00", "Vulnerable", "Secretaria de Educacion", "1152710") + "\n\n";

        // cupo de 3 a proposito, para probar el rechazo por falta de cupos
        cad += this.crearNuevoCurso("Diseño de Prototipos en Impresion 3D", this.buscarLaboratorio("L03").getTipoLab(), "L03", 3,
                "21/09/2026", "25/09/2026", "08:00", "12:00", "General", "UFPS", "1152719") + "\n\n";

        // mismo instructor y fechas que el primer curso, pero en otro horario: no debe haber cruce
        cad += this.crearNuevoCurso("Introduccion a IoT con Arduino", this.buscarLaboratorio("L04").getTipoLab(), "L04", 24,
                "10/09/2026", "12/09/2026", "14:00", "18:00", "Empresarial", "Camara de Comercio de Cucuta", "1152727") + "\n\n";

        cad += this.crearNuevoCurso("Produccion de Contenidos Digitales", this.buscarLaboratorio("L05").getTipoLab(), "L05", 20,
                "28/09/2026", "02/10/2026", "08:00", "12:00", "General", "UFPS", "1152710");

        return cad;
    }

    // Registra participantes nuevos, abre las inscripciones de 3 cursos e inscribe personas en ellos
    // Se debe llamar DESPUES de crearCursosPrueba, porque usa los codigos C001, C002 y C003
    public String crearInscripcionesPrueba(){
        Curso myC1 = this.buscarCurso("C001");
        Curso myC2 = this.buscarCurso("C002");
        Curso myC3 = this.buscarCurso("C003");

        if(myC1 == null || myC2 == null || myC3 == null) return "Primero se deben crear los cursos de prueba";
        // si ya existe el primer participante de prueba, estos datos ya se crearon antes
        if(this.buscarParticipante("1090101") != null) return "Los datos de prueba ya fueron creados";

        // nombre, id, correo, telefono, rol, tipo de poblacion, vinculacion, entidad, entidad publica
        this.registrarPersona("Ana Perez", "1090101", "anaP@ufps.edu.co", "310 1112233", "Participante", "General", "Estudiante ufps", "", false);
        this.registrarPersona("Juan Rojas", "1090102", "juanR@gmail.com", "311 2223344", "Participante", "Vulnerable", "Externo", "Fundacion Esperanza", false);
        this.registrarPersona("Laura Gomez", "1090103", "lauraG@ufps.edu.co", "312 3334455", "Participante", "General", "Docente ufps", "", false);
        this.registrarPersona("Camilo Suarez", "1090104", "camiloS@gmail.com", "313 4445566", "Participante", "Empresarial", "Externo", "Camara de Comercio", false);
        this.registrarPersona("Sofia Mendoza", "1090105", "sofiaM@ufps.edu.co", "314 5556677", "Participante", "Vulnerable", "Estudiante ufps", "", false);

        myC1.setEstado("Inscripciones abiertas");
        myC2.setEstado("Inscripciones abiertas");
        myC3.setEstado("Inscripciones abiertas");

        // cada posicion de ids va con la misma posicion de cursos: el primero inscribe a Ana en C001, el segundo a Freddy en C001...
        String[] ids = {"1090101", "1152286", "1090102", "1152579", "1090102", "1090105", "1090103", "1090104", "1152720", "1090101"};
        String[] cursos = {"C001", "C001", "C001", "C002", "C002", "C002", "C003", "C003", "C003", "C003"};

        String cad = "";
        for(int i = 0; i < ids.length; i++){
            // primero se revisan cupos y que no este inscrita, y solo si pasa se inscribe (la ultima fila debe fallar por cupo)
            String resultado = this.verificarParametrosInicialesIns(ids[i], cursos[i]);
            if(resultado.isEmpty()){
                resultado = this.inscribirParticipante(ids[i], cursos[i], "01/09/2026"); // fecha anterior al inicio de los tres cursos
            }
            cad += resultado + "\n\n";
        }

        return cad;
    }
    
    public String consultarLaboratorio(String codLab){
        
        Laboratorio myLab = this.buscarLaboratorio(codLab);
        String cad = "";
        
        if(myLab != null){
            cad = "Laboratorio: " + myLab.getTipoLab() + "\nCapacidad: " + myLab.getCapacidadMax() + "  Estado: " + myLab.getEstado() + 
                        "\nRECURSOS\n" + myLab.listarRecursosLab();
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
    
    public String listarTodosLaboratorios(){
        String cad = "";
        
        for(int i = 0; i < this.myLaboratorios.size(); i++){
            cad += this.myLaboratorios.get(i).getCodigo() + " - " + this.myLaboratorios.get(i).getTipoLab() + "/";
        }
        return cad;
    }
    
    public String listarRecursosLab(String codLab){
        String cad = "";
        
        for(int i = 0; i < this.myLaboratorios.size(); i++){
            if(this.myLaboratorios.get(i).getCodigo().equals(codLab)){
                cad += this.myLaboratorios.get(i).listarRecursosLabSustentacion();
            }
        }
        
        return cad;
    }
    
    public String listarRecursosInvNoLab(String codLab){
        String cad = "";
        
        for(int i = 0; i < this.myLaboratorios.size(); i++){
            if(!this.myLaboratorios.get(i).getCodigo().equals(codLab)){
                cad += this.listarRecursosLab(this.myLaboratorios.get(i).getCodigo());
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
        if(!myLab.verificarCapacidad(cupos)) return "La cantidad de cupos del curso supera la cantidad maxima de cupos del laboratorio";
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
    
    // No existe cruce de fecha y horario con otro curso del mismo laboratorio.
    
    private boolean verificarCruceEnLaboratorio(Laboratorio myLab, String fechaIni, String fechaFin,
            String horarioIni, String horarioFin){
        
        for(Curso myC : this.myCursos){
            
            if(this.verificarCursoVigente(myC) && myC.getMyLaboratorio().getCodigo().equals(myLab.getCodigo())
                    && myC.verificarCruceConHorario(fechaIni, fechaFin, horarioIni, horarioFin)){
                return true;
            }
        }
        return false;
    }
    
    private boolean verificarCursoVigente(Curso myC){
        if(!myC.getEstado().equals("Finalizado") && !myC.getEstado().equals("Cancelado")) return true;
        return false;
    }
 
    private Persona buscarPersona(String id){
        
        for(Persona myIns : this.myInstructores){
            if(myIns.getIdentificacion().equals(id)) return myIns;
        }
        
        return null;
    }
    
    public String completarPersonaYaRegistrada(String id){
        Participante myP = this.buscarParticipante(id);
        
        if(myP == null){
            return "";
        }
        
        String tipoEmpresa = "";
        if(myP.isEmpresaPublica()) tipoEmpresa = "Publica";
        if(!myP.isEmpresaPublica()) tipoEmpresa = "Privada";
        
        return myP.getNombre() + "/" + myP.getIdentificacion() + "/" + myP.getCorreo() + "/" + myP.getTelefono() +
                "/" + myP.getRol() + "/" + myP.getTipoPob() + "/" + myP.getTipComunidad() + "/" + myP.getNomEntidad() + "/" + tipoEmpresa;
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
            if(this.verificarCursoVigente(myC) && myC.getMyInstructor().equals(instructor)
                    && myC.verificarCruceConHorario(fechaIni, fechaFin, horarioIni, horarioFin)){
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
    
    private Participante buscarParticipante(String id){
        for(Participante myP : this.myParticipantes){
            if(myP.getIdentificacion().equals(id)) return myP;
        }
        return null;
    }
    
    public String listarCursosDisp(){
        String cad = "";
        for(Curso myC : this.myCursos){
            if(myC.puedeIniciar()){
                cad += myC.getCodigo() + " - " + myC.getNombre() + "/";
            }
        }
        return cad;
    }
    
    public String registrarPersona(String nombre, String id, String correo, String telefono,
            String rol, String tipoPoblacion, String vinculacion, String nomEntidad, boolean tipoEmpresa){
        
        Participante myP = null;
        
        if(vinculacion.equals("Externo")){
            myP = new Participante(nombre, id, correo, telefono, rol, tipoPoblacion, vinculacion, nomEntidad, tipoEmpresa);
            this.myParticipantes.add(myP);
            return "Registro exitoso";
        }
        
        myP = new Participante(nombre, id, correo, telefono, rol, tipoPoblacion, vinculacion);
        this.myParticipantes.add(myP);
        return "Registro exitoso";
    }
    
    public String obtenerPoblacionObj(String codCurso){
        Curso myC = this.buscarCurso(codCurso);
        return myC.getPoblacionObj();
    }
    
    public String verificarParametrosInicialesIns(String id, String codCurso){  //Verifica cupos y que la persona no este inscrita
        
        Curso myC = this.buscarCurso(codCurso);
        
        if(myC.darCuposDisponibles() <= 0) return "No hay mas cupos disponibles para este curso";
        if(myC.verificarPersonaInscrita(id)) return "La persona ya se encuentra inscrita a este curso";
        
        return "";
    }
    
    public String inscribirParticipante(String id, String codCurso, String fechaIns){
        
        Participante myP = this.buscarParticipante(id);
        Curso myC = this.buscarCurso(codCurso);
        
        if(myP == null) return "La identificacion del usuario no se encuentra registrada en el sistema"; 
        if(myC.verificarPersonaInscrita(id)) return "El participante ya se encuentra inscrito al curso seleccionado";
        if(!myC.verificarPoblacionObj(myP)) return "El participante no cumple con la poblacion objetivo del curso";
        if(!myC.validarFechaIns(fechaIns)) return "La fecha de inscripcion debe ser hasta el " + myC.getFechaIni();
        
        return myC.inscribirParticipante(fechaIns, myP);
    }
    
    // Preparar e iniciar un curso
    
    public String listarCursosAbrir(){
        String cad = "";
        for(Curso myC : this.myCursos){
            if(myC.puedeIniciar()){
                cad += myC.getCodigo() + " - " + myC.getNombre() + "/";
            }
        }
        return cad;
    }
    
    // Listar los recursos disponibles en el laboratorio con el mismo area tecnologica del curso
    public String listarRecursosParaC(String codC){
        Curso myC = this.buscarCurso(codC);
        return myC.getMyLaboratorio().listarRecParaCurso();
    }
    
    public boolean verificarLabDisp(String codC){
        Curso myC = this.buscarCurso(codC);
        return myC.getMyLaboratorio().verificarDisponible();
    }
    
    public String iniciarCurso(String codCurso, String[] codRecursos, int[] cantidades){
        Curso myC = this.buscarCurso(codCurso);
        Laboratorio myLab = myC.getMyLaboratorio();

        if(!myC.puedeIniciar()) return "El curso no se puede iniciar (estado actual: " + myC.getEstado() + ")";
        if(!myLab.verificarDisponible()) return "El laboratorio no se encuentra disponible";
        if(!this.verificarRecursosDisponibles(myLab, codRecursos, cantidades)) return "El curso no puede iniciar: no hay disponibilidad suficiente de los recursos solicitados";

        // Todo está disponible: ahora sí se entrega
        String cad = "INICIO DE CURSO: " + myC.getCodigo() + " - " + myC.getNombre() +
                     "\nInstructor: " + myC.getMyInstructor().getNombre() +
                     "\n\nRECURSOS ENTREGADOS\n";

        for(int i = 0; i < codRecursos.length; i++){
            int pos = myLab.buscarPosicionRecurso(codRecursos[i]);  // fila de la matriz del curso
            Recurso myR = myLab.buscarRecurso(codRecursos[i]);

            myR.entregarUnidades(cantidades[i]);
            myC.registrarEntrega(pos, cantidades[i]);

            cad += myR.getDescripcion() + ": " + cantidades[i] + "\n";
        }

        myC.setEstado("En formacion");
        myLab.setEstado("Ocupado");

        return cad + "\nCurso: " + myC.getEstado() +
                     "\nLaboratorio " + myLab.getCodigo() + ": " + myLab.getEstado();
    }
    
    private boolean verificarRecursosDisponibles(Laboratorio myLab, String[] codRecursos, int[] cantidades){
        if(codRecursos.length == 0 || codRecursos.length != cantidades.length) return false;

        for(int i = 0; i < codRecursos.length; i++){
            Recurso myR = myLab.buscarRecurso(codRecursos[i]);
            if(myR == null || !myR.verificarDisponibilidad(cantidades[i])) return false;
        }
        return true;
    }
    
    public String listarInformacionSustDos(String codLab){
        String cad = "";
        Laboratorio myLab = this.buscarLaboratorio(codLab);
        
        for(Curso myC : this.myCursos){
            if(myC.getAreaTecnologica().equals(myLab.getTipoLab())){
                cad += myC.listarDatosCurso() + "\n******** RECURSOS ASIGNADOS ********\n" + myC.listarEntregas()
                        + "\n******** PARTICIPANTES ********\n" + myC.listarInscritos() + "//";
            }
        }
        
        return cad;
    }
    
    // Cerrar el curso y conciliar recursos
    
    // Cursos que se pueden cerrar: los que estan en formacion
    public String listarCursosCerrar(){
        String cad = "";
        for(Curso myC : this.myCursos){
            if(myC.getEstado().equals("En formacion")){
                cad += myC.getCodigo() + " - " + myC.getNombre() + "/";
            }
        }
        return cad;
    }

    public String listarEntregasCurso(String codCurso){
        Curso myC = this.buscarCurso(codCurso);
        return "RECURSOS ENTREGADOS AL CURSO " + myC.getCodigo() + " - " + myC.getNombre() + "\n\n" + myC.listarEntregasRF5();
    }

    public String listarRecursosPorConciliar(String codCurso){
        return this.buscarCurso(codCurso).listarPorConciliar();
    }

    // Regla de RF5: entregados = buenos + dañados + perdidos (y ninguno puede ser negativo)
    private boolean verificarConciliacion(int entregados, int buenos, int danados, int perdidos){
        if(buenos < 0 || danados < 0 || perdidos < 0) return false;
        return entregados == buenos + danados + perdidos;
    }

    public String conciliarRecurso(String codCurso, String codRecurso, int buenos, int danados, int perdidos){
        Curso myC = this.buscarCurso(codCurso);
        int pos = myC.getMyLaboratorio().buscarPosicionRecurso(codRecurso); // fila de este recurso en la matriz del curso
        int entregados = myC.getCantEntregada(pos);

        if(entregados <= 0) return "A este curso no se le entrego ese recurso";
        if(myC.verificarEntregaConciliada(pos)) return "Ese recurso ya fue conciliado";
        if(!this.verificarConciliacion(entregados, buenos, danados, perdidos)){
            return "No se acepta la conciliacion: lo entregado (" + entregados + ") debe ser igual a " +
                   "buenos + danados + perdidos (" + (buenos + danados + perdidos) + ")";
        }
        if(!myC.conciliarEntrega(pos, buenos, danados, perdidos)) return "No se pudo conciliar el recurso";

        Recurso myR = myC.getMyLaboratorio().obtenerRecurso(pos);
        return "CONCILIACION REGISTRADA\n" + myR.getDescripcion() +
               "\nEntregados: " + entregados + " | Bien: " + buenos + " | Danados: " + danados + " | Perdidos: " + perdidos;
    }

    public String cerrarCurso(String codCurso){
        Curso myC = this.buscarCurso(codCurso);
        Laboratorio myLab = myC.getMyLaboratorio();

        // este if es necesario: si se cierra dos veces, el laboratorio podria estar ocupado por OTRO curso y se liberaria mal
        if(!myC.getEstado().equals("En formacion")) return "El curso no se encuentra en formacion";
        if(!myC.verificarCursoConciliado()) return "El curso no puede cerrar: faltan recursos por conciliar";

        // Se pone "Cerrado" y no "Finalizado" porque el curso solo termina de forma academica en el RF6,
        // cuando se registran la asistencia y la nota de los participantes. Aqui solo se indica que los recursos ya fueron devueltos y conciliados
        myC.setEstado("Cerrado");
        //solo se libera si estaba Ocupado, si esta en Mantenimiento conserva ese estado
        if(myLab.getEstado().equals("Ocupado")) myLab.setEstado("Disponible");

        return myC.listarCierre();
    }
    
    // Finalizar la formación y certificacion
    
    // Cursos listos para RF6: los que ya cerraron y conciliaron sus recursos
    public String listarCursosFinalizar(){
        String cad = "";
        for(Curso myC : this.myCursos){
            if(myC.getEstado().equals("Cerrado")){
                cad += myC.getCodigo() + " - " + myC.getNombre() + "/";
            }
        }
        return cad;
    }

    public String listarParticipantesPendientes(String codCurso){
        return this.buscarCurso(codCurso).listarParticipantesPendientes();
    }

    public String listarResultadosCurso(String codCurso){
        return this.buscarCurso(codCurso).listarResultados();
    }

    public String registrarResultadoParticipante(String codCurso, String idPersona,
            double asistencia, double notaFinal){
        Curso myC = this.buscarCurso(codCurso);

        if(!myC.getEstado().equals("Cerrado")) return "El curso no se encuentra cerrado";
        if(!myC.registrarResultadoParticipante(idPersona, asistencia, notaFinal)){
            return "No se pudo registrar: la asistencia debe estar entre 0 y 100 y la nota entre 0 y 5";
        }
        return "RESULTADO REGISTRADO";
    }

    public String finalizarCurso(String codCurso){
        Curso myC = this.buscarCurso(codCurso);

        if(!myC.getEstado().equals("Cerrado")) return "El curso no se encuentra cerrado";
        if(!myC.verificarResultadosCompletos()) return "El curso no puede finalizar: faltan participantes por registrar";

        // Los recursos ya se conciliaron en el RF5 (por eso el curso esta "Cerrado"), aqui solo falta la parte academica
        myC.setEstado("Finalizado");
        return myC.listarResultados(); // se arma DESPUES del cambio para que muestre el estado Finalizado
    }
    
    // Consultas e informes
    
    public String darInformeCurso(String codCurso){
        return this.buscarCurso(codCurso).darInforme();
    }

    public String darInformeInventarioLaboratorio(String codLab){
        return this.buscarLaboratorio(codLab).darInventario();
    }

    // Cuenta los cursos que estan en un estado
    private int contarCursosPorEstado(String estadoCurso){
        int cont = 0;
        for(Curso myC : this.myCursos){
            if(myC.getEstado().equals(estadoCurso)) cont++;
        }
        return cont;
    }

    // Cuenta los cursos realizados (finalizados) de un area tecnologica
    private int contarCursosRealizadosArea(String area){
        int cont = 0;
        for(Curso myC : this.myCursos){
            if(myC.getEstado().equals("Finalizado") && myC.getAreaTecnologica().equals(area)) cont++;
        }
        return cont;
    }

    // Recorre las areas (una por laboratorio) y se queda con la que tiene mas cursos realizados
    private String buscarAreaMayorCursos(){
        String area = "";
        int mayor = 0;

        for(Laboratorio myLab : this.myLaboratorios){
            int cant = this.contarCursosRealizadosArea(myLab.getTipoLab());
            // con ">" y no ">=", si dos areas empatan se queda la primera que se encontro
            if(cant > mayor){
                mayor = cant;
                area = myLab.getTipoLab();
            }
        }

        if(mayor == 0) return "Ningun curso finalizado todavia";
        return area + " (" + mayor + " cursos)";
    }

    // Suma las afectaciones de todos los laboratorios
    private double calcularValorTotalAfectaciones(){
        double total = 0;
        for(Laboratorio myLab : this.myLaboratorios){
            total += myLab.calcularValorAfectaciones();
        }
        return total;
    }

    public String darInformeConsolidado(){
        // los cursos con inscripciones abiertas siguen siendo cursos programados que aun no inician
        int programados = this.contarCursosPorEstado("Programado") + this.contarCursosPorEstado("Inscripciones abiertas");

        return "INFORME CONSOLIDADO DEL FABLAB" +
               "\n\nCursos programados: " + programados +
               "\nCursos en formacion: " + this.contarCursosPorEstado("En formacion") +
               "\nCursos cerrados (pendientes por finalizar): " + this.contarCursosPorEstado("Cerrado") +
               "\nCursos finalizados: " + this.contarCursosPorEstado("Finalizado") +
               "\nCursos cancelados: " + this.contarCursosPorEstado("Cancelado") +
               "\n\nArea con mayor numero de cursos realizados: " + this.buscarAreaMayorCursos() +
               "\nValor total de daños y perdidas: $" + (long) this.calcularValorTotalAfectaciones();
    }
    
    // Todos los cursos para el combo de informes: "codigo - nombre/"
    public String listarTodosCursos(){
        String cad = "";
        for(Curso myC : this.myCursos){
            cad += myC.getCodigo() + " - " + myC.getNombre() + "/";
        }
        return cad;
    }
    
}