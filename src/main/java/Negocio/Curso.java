package Negocio;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Curso {
    private static final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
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
    private Persona myInstructor;
    private Laboratorio myLaboratorio;
    private HashSet<Inscripcion> myInscripciones;
    private int[][] entregas; // fila:[posición del recurso en el laboratorio] columna:[0 entregada, 1 buena, 2 dañada, 3 perdida]
    // 0 -> cantidad que se le entrego, 1 -> cantidad que se entrega en buen estado, 2 -> cantidad dañana, etc... ([0] = [1] + [2] + [3])
    
    public Curso(String nombre, String areaTecnologica, String codigo, Laboratorio myLaboratorio, int cupos,
            String fechaIni, String fechaFin, String horarioIni, String horarioFin, String poblacionObj,
            String entidadSolicitante, Persona myInstructor) {
        this.nombre = nombre;
        this.areaTecnologica = areaTecnologica;
        this.codigo = codigo;
        this.myLaboratorio = myLaboratorio;
        this.entregas = new int[myLaboratorio.getNumRecursos()][4]; // 4 son la cantidad de columnas, siendo 0, 1, 2 y 3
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

    public Persona getMyInstructor() {
        return myInstructor;
    }

    public void setMyInstructor(Persona myInstructor) {
        this.myInstructor = myInstructor;
    }

    // metodos
    
    public int darCuposDisponibles(){ // Calcula y devuelve cuántos cupos quedan libres (cupos máximos - inscritos actuales)
        return this.getCupos() - this.myInscripciones.size();
    }
    
    public boolean verificarCruceConHorario(String fechaIni, String fechaFin,
            String horarioIni, String horarioFin) { // Verifica si este curso se cruza en fechas y horario con el rango recibido
        
        LocalDate fechaIniNuevo = LocalDate.parse(fechaIni, formato);
        LocalDate fechaFinNuevo = LocalDate.parse(fechaFin, formato);
        LocalTime horIniNuevo = LocalTime.parse(horarioIni);
        LocalTime horFinNuevo = LocalTime.parse(horarioFin);

        LocalDate fechaIniC = LocalDate.parse(this.getFechaIni(), formato);
        LocalDate fechaFinC = LocalDate.parse(this.getFechaFin(), formato);
        LocalTime horIniC = LocalTime.parse(this.getHorarioIni());
        LocalTime horFinC = LocalTime.parse(this.getHorarioFin());
        
        //!after es equivalente a un <=  // mientras que before solo es < estricto
        boolean cruzaFecha = !fechaIniNuevo.isAfter(fechaFinC) && !fechaIniC.isAfter(fechaFinNuevo);
        boolean cruzaHorario = horIniNuevo.isBefore(horFinC) && horIniC.isBefore(horFinNuevo);

        return cruzaFecha && cruzaHorario; // true -> existe un cruce
    }
    
    public boolean verificarPersonaInscrita(String idPersona) { // Verifica si una persona (por su id) ya está inscrita en este curso
        for(Inscripcion myI : this.myInscripciones){
            if(myI.getMyParticipante().getIdentificacion().equals(idPersona)) return true;
        }
        return false;
    }
    
    // Un curso General admite a cualquiera, los demas exigen que el tipo de poblacion coincida
    public boolean verificarPoblacionObj(Participante myP){
        if(this.poblacionObj.equals("General")) return true;
        return myP.getTipoPob().equals(this.poblacionObj);
    }
    
    public boolean validarFechaIns(String fechaIns){
        LocalDate fechaInscripcion = LocalDate.parse(fechaIns, formato);
        LocalDate fechaIniC = LocalDate.parse(this.fechaIni, formato);
        
        return !fechaInscripcion.isAfter(fechaIniC);
    }
    
    public String inscribirParticipante(String fechaIns, Participante myP){
        
        Inscripcion myIns = new Inscripcion(this.generarNumInscripcion(), fechaIns, myP);
        this.myInscripciones.add(myIns);
        
        return listarDatosIns(myIns);
    }
    
    private String listarDatosIns(Inscripcion myIns){
        return "Inscripcion exitosa\n" + "Inscripcion: " + myIns.getNumero() +
                "\nParticipante: " + myIns.getMyParticipante().getIdentificacion() + " - " + myIns.getMyParticipante().getNombre()
                + "\nVinculacion: " + myIns.getMyParticipante().getTipComunidad() +
                "\nCurso: " + this.codigo + " - " + this.nombre + "\nEstado: " + myIns.getEstado() +
                "\nCupos disponibles: " + this.darCuposDisponibles();
    }
    
    private String generarNumInscripcion(){
        return String.format("I-%03d", this.myInscripciones.size() + 1);
    }
    
    // Suma la cantidad entregada al curso de un recurso (columna 0 de su fila)
    public void registrarEntrega(int posRecurso, int cantidad){
        this.entregas[posRecurso][0] += cantidad;
    }

    public int getCantEntregada(int posRecurso){
        return this.entregas[posRecurso][0];
    }

    public boolean puedeIniciar(){
        if(this.estado.equals("Programado") || this.estado.equals("Inscripciones abiertas")) return true;
        return false;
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
    
    public String listarDatosCurso(){
        return "codigoCurso: " + this.codigo + "   Nombre: " + this.nombre + "   fecha: " + this.fechaIni + " al " +
                this.fechaFin + "   Horario: " + this.horarioIni + " - " + this.horarioFin + "\nInstructor: " +
                this.getMyInstructor().getNombre() + "   Cupo: " + this.getCupos() + " Estado: " + this.estado;
    }
    
    // Lista los participantes inscritos
    public String listarInscritos(){
        String cad = "";
        for(Inscripcion myI : this.myInscripciones){
            cad += "Cedula: " + myI.getMyParticipante().getIdentificacion() + "    Nombre: " +
                   myI.getMyParticipante().getNombre() + "   Correo: " + myI.getMyParticipante().getCorreo() +
                   "   Rol: " + myI.getMyParticipante().getTipComunidad() + "\n";  // uso myI.getMyParticipante().getTipComunidad() porque el rol(Estudiante, docente o externo) lo guardo en tipComunidad
            
            if(myI.getMyParticipante().getTipComunidad().equals("Externo")){
                cad += "***Nombre Entidad: " + myI.getMyParticipante().getNomEntidad() + " ***\n";
            }
        }
        return cad;
    }
    
    //Recursos entregados a un curso
    // Recorre la matriz: cada fila i es un recurso del laboratorio, columna 0 = cantidad entregada
    public String listarEntregas(){
        String cad = "";
        for(int i = 0; i < this.entregas.length; i++){
            if(this.entregas[i][0] > 0){ // solo los recursos que realmente se entregaron
                cad += this.myLaboratorio.darDescripcionRecurso(i) + "   Total Entregado: " + this.entregas[i][0] + this.myLaboratorio.darRecursosDisponibles(i) + "\n";
            }
        }
        return cad;
    }
    
    // Suma lo devuelto en las columnas 1, 2 y 3 y lo compara con lo entregado (columna 0)
    // entregada > 0 evita decir que "esta conciliado" un recurso que nunca se entrego (0 = 0 + 0 + 0)
    public boolean verificarEntregaConciliada(int pos){
        int devuelto = this.entregas[pos][1] + this.entregas[pos][2] + this.entregas[pos][3];
        return this.entregas[pos][0] > 0 && devuelto == this.entregas[pos][0];
    }

    // El curso esta conciliado cuando TODOS los recursos entregados estan conciliados
    public boolean verificarCursoConciliado(){
        for(int i = 0; i < this.entregas.length; i++){ // for normal porque necesito la fila i
            // solo importan las filas con entrega: los recursos que no se pidieron no se concilian
            if(this.entregas[i][0] > 0 && !this.verificarEntregaConciliada(i)) return false;
        }
        return true;
    }

    // Guarda lo devuelto en la matriz y le pide al recurso que actualice el inventario
    public boolean conciliarEntrega(int pos, int buenas, int danadas, int perdidas){
        Recurso myR = this.myLaboratorio.obtenerRecurso(pos);
        if(!myR.conciliarUnidades(buenas, danadas, perdidas)) return false; // si el inventario no lo acepta, no se guarda nada
        this.entregas[pos][1] = buenas;   // = y no +=, porque cada recurso se concilia una sola vez
        this.entregas[pos][2] = danadas;
        this.entregas[pos][3] = perdidas;
        return true;
    }

    // Suma el costo de los daños y el valor de las perdidas de todos los recursos del curso
    public double calcularValorAfectaciones(){
        double total = 0;
        for(int i = 0; i < this.entregas.length; i++){
            Recurso myR = this.myLaboratorio.obtenerRecurso(i); // el recurso de la fila i
            total += myR.calcularCostoDanos(this.entregas[i][2]) + myR.calcularValorPerdidas(this.entregas[i][3]);
        }
        return total; // las filas sin entrega tienen 0 dañadas y 0 perdidas, asi que suman 0
    }

    // Texto para el combo: "codigo - nombre/" solo de los recursos entregados que faltan por conciliar
    public String listarPorConciliar(){
        String cad = "";
        for(int i = 0; i < this.entregas.length; i++){
            if(this.entregas[i][0] > 0 && !this.verificarEntregaConciliada(i)){
                Recurso myR = this.myLaboratorio.obtenerRecurso(i);
                cad += myR.getIdentificacion() + " - " + myR.getDescripcion() + "/";
            }
        }
        return cad;
    }

    // Texto para el JTextArea: cada recurso entregado con sus cantidades y si ya esta conciliado
    public String listarEntregasRF5(){
        String cad = "";
        for(int i = 0; i < this.entregas.length; i++){
            if(this.entregas[i][0] > 0){
                Recurso myR = this.myLaboratorio.obtenerRecurso(i);
                cad += myR.getIdentificacion() + " - " + myR.getDescripcion() + " | Entregados: " + this.entregas[i][0] +
                       " | Bien: " + this.entregas[i][1] + " | Dañados: " + this.entregas[i][2] +
                       " | Perdidos: " + this.entregas[i][3];
                if(this.verificarEntregaConciliada(i)) cad += " | CONCILIADO\n";
                else cad += " | PENDIENTE\n";
            }
        }
        return cad;
    }

    // Arma el informe del cierre. Se llama DESPUES de cambiar los estados, para que muestre Finalizado y Disponible
    public String listarCierre(){
        String cad = "CIERRE DEL CURSO " + this.codigo +
                     "\nLaboratorio: " + this.myLaboratorio.getCodigo() + " - " + this.myLaboratorio.getTipoLab() + "\n";

        for(int i = 0; i < this.entregas.length; i++){
            if(this.entregas[i][0] > 0){
                Recurso myR = this.myLaboratorio.obtenerRecurso(i);
                // (long) quita los decimales: 450000.0 se muestra como 450000
                cad += "\n" + myR.getDescripcion() +
                       "\nEntregados: " + this.entregas[i][0] + " | Bien: " + this.entregas[i][1] +
                       " | Dañados: " + this.entregas[i][2] + " | Perdidos: " + this.entregas[i][3] +
                       "\nCosto estimado dano: $" + (long) myR.calcularCostoDanos(this.entregas[i][2]) +
                       "\nValor perdida: $" + (long) myR.calcularValorPerdidas(this.entregas[i][3]) + "\n";
            }
        }

        return cad + "\nVALOR TOTAL AFECTACION: $" + (long) this.calcularValorAfectaciones() +
               "\nCurso: " + this.estado + "\nLaboratorio: " + this.myLaboratorio.getEstado();
    }
    
    // Busca la inscripcion de una persona dentro de este curso, devuelve null si no esta inscrita
    private Inscripcion buscarInscripcion(String idPersona){
        for(Inscripcion myI : this.myInscripciones){
            if(myI.getMyParticipante().getIdentificacion().equals(idPersona)) return myI;
        }
        return null;
    }

    // Texto para el combo: "id - nombre/" de los participantes que aun no tienen resultado
    public String listarParticipantesPendientes(){
        String cad = "";
        for(Inscripcion myI : this.myInscripciones){
            if(!myI.verificarResultadoRegistrado()){
                cad += myI.getMyParticipante().getIdentificacion() + " - " + myI.getMyParticipante().getNombre() + "/";
            }
        }
        return cad;
    }

    // Le pide a la inscripcion de esa persona que guarde su asistencia y su nota
    public boolean registrarResultadoParticipante(String idPersona, double asistencia, double nota){
        Inscripcion myI = this.buscarInscripcion(idPersona);
        if(myI == null) return false;
        return myI.registrarResultado(asistencia, nota); // false si los valores estan fuera de rango
    }

    // El curso solo puede finalizar cuando TODOS los inscritos ya tienen resultado
    public boolean verificarResultadosCompletos(){
        for(Inscripcion myI : this.myInscripciones){
            if(!myI.verificarResultadoRegistrado()) return false; // con uno pendiente basta para rechazar
        }
        return true;
    }

    // Cuenta las inscripciones que estan en un estado (Aprobado o No aprobado)
    public int contarInscripcionesPorEstado(String estadoIns){
        int cont = 0;
        for(Inscripcion myI : this.myInscripciones){
            if(myI.getEstado().equals(estadoIns)) cont++;
        }
        return cont;
    }

    // Porcentaje de inscritos que obtuvieron certificado
    public double calcularPorcentajeCertificacion(){
        if(this.myInscripciones.size() == 0) return 0; // evita dividir por cero cuando nadie se inscribio
        // se multiplica por 100.0 (con decimal) porque con 100 la division seria entera: 14 * 100 / 18 daria 77 y no 77.77
        return this.contarInscripcionesPorEstado("Aprobado") * 100.0 / this.myInscripciones.size();
    }

    // Informe del RF6: cada participante con su resultado y al final los totales
    public String listarResultados(){
        String cad = "CURSO: " + this.codigo + " - " + this.nombre + "\n\n";

        for(Inscripcion myI : this.myInscripciones){
            cad += myI.getMyParticipante().getNombre() + " | " + myI.listarResultado() + "\n";
        }

        return cad + "\nInscritos: " + this.myInscripciones.size() + " | " + this.listarTotalesCertificacion() +
           "\nEstado del curso: " + this.estado;
    }
    
    private String listarTotalesCertificacion(){
        // Math.round(x * 10) / 10.0 redondea a un decimal: 77.77 -> 77.8 // 777.7 -> 778
        return "Certificados: " + this.contarInscripcionesPorEstado("Aprobado") +
               " | No certificados: " + this.contarInscripcionesPorEstado("No aprobado") +
               "\nPorcentaje certificacion: " + Math.round(this.calcularPorcentajeCertificacion() * 10) / 10.0 + "%";
    }
    
    // Informe de RF7: datos generales, estado, instructor, inscritos y cupos
    public String darInforme(){
        String cad = "INFORME DEL CURSO " + this.codigo + " - " + this.nombre +
                     "\nArea tecnologica: " + this.areaTecnologica +
                     "\nLaboratorio: " + this.myLaboratorio.getCodigo() + " - " + this.myLaboratorio.getTipoLab() +
                     "\nInstructor: " + this.myInstructor.getIdentificacion() + " - " + this.myInstructor.getNombre() +
                     "\nFecha: " + this.fechaIni + " al " + this.fechaFin +
                     "\nHorario: " + this.horarioIni + " - " + this.horarioFin +
                     "\nPoblacion objetivo: " + this.poblacionObj +
                     "\nEntidad solicitante: " + this.entidadSolicitante +
                     "\nEstado: " + this.estado +
                     "\n\nCupo maximo: " + this.cupos +
                     "\nInscritos: " + this.myInscripciones.size() +
                     "\nCupos disponibles: " + this.darCuposDisponibles();

        // la certificacion solo existe cuando el curso ya se finalizo en RF6, por eso se agrega unicamente en ese estado
        if(this.estado.equals("Finalizado")){
            cad += "\n" + this.listarTotalesCertificacion();
        }
        return cad;
    }
    
}
