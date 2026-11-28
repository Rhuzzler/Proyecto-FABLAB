package Negocio;

public class Inscripcion {

    private String numero;
    private String fechaInscripcion;
    private Participante myParticipante;
    private double porcentajeAsistencia;
    private double notaFinal;
    private String estado; // Inscrito, Retirado, Aprobado, No aprobado
    private boolean certificado;
    private String causaNoCertificado; // motivo si no se certifica

    public Inscripcion(String numero, String fechaInscripcion,
            Participante myParticipante){
        this.numero = numero;
        this.fechaInscripcion = fechaInscripcion;
        this.myParticipante = myParticipante;
        this.porcentajeAsistencia = 0;
        this.notaFinal = 0;
        this.estado = "Inscrito";
        this.certificado = false;
        this.causaNoCertificado = "";
    }

    public String getNumero(){
        return numero;
    }

    public void setNumero(String numero){
        this.numero = numero;
    }

    public String getFechaInscripcion(){
        return fechaInscripcion;
    }

    public void setFechaInscripcion(String fechaInscripcion){
        this.fechaInscripcion = fechaInscripcion;
    }

    public Participante getMyParticipante(){
        return myParticipante;
    }

    public void setMyParticipante(Participante myParticipante){
        this.myParticipante = myParticipante;
    }

    public double getPorcentajeAsistencia(){
        return porcentajeAsistencia;
    }

    public double getNotaFinal(){
        return notaFinal;
    }

    public String getEstado(){
        return estado;
    }

    public boolean isCertificado(){
        return certificado;
    }

    public String getCausaNoCertificado(){
        return causaNoCertificado;
    }

    // metodos

    // Registra la asistencia y la nota final del participante en este curso
    public boolean registrarResultado(double asistencia, double nota){
        if(asistencia < 0 || asistencia > 100 || nota < 0 || nota > 5) return false; // fuera de rango: no se guarda nada
        this.porcentajeAsistencia = asistencia;
        this.notaFinal = nota;
        this.certificado = this.verificarCertificacion(); // se calcula DESPUES de guardar, porque usa los atributos

        if(this.certificado){
            this.estado = "Aprobado"; // cumple asistencia y nota
            this.causaNoCertificado = "";
        }
        else{
            this.estado = "No aprobado";
            this.causaNoCertificado = this.darCausaNoCertificado();
        }
        return true;
    }

    // Obtiene certificado quien cumple las DOS condiciones a la vez: asistencia >= 80 y nota >= 3.0
    public boolean verificarCertificacion(){
        return this.porcentajeAsistencia >= 80 && this.notaFinal >= 3.0;
    }

    // Devuelve la causa por la cual el participante no fue certificado
    public String darCausaNoCertificado(){
        String causa = "";
        if(this.porcentajeAsistencia < 80) causa = "Asistencia insuficiente";
        if(this.notaFinal < 3.0){
            if(!causa.isEmpty()) causa += " y "; // si fallan las dos condiciones se muestran juntas
            causa += "Nota insuficiente";
        }
        return causa; // si cumple todo devuelve "" (vacio)
    }

    // Mientras el estado siga en "Inscrito" el participante todavia no tiene resultado
    public boolean verificarResultadoRegistrado(){
        return !this.estado.equals("Inscrito");
    }

    // Una linea con el resultado: asistencia, nota y si fue certificado (o la causa)
    public String listarResultado(){
        if(!this.verificarResultadoRegistrado()) return "Resultado pendiente";
        String cad = "Asistencia: " + this.porcentajeAsistencia + "% | Nota: " + this.notaFinal + " | ";
        if(this.certificado) return cad + "CERTIFICADO";
        return cad + "NO CERTIFICADO - " + this.causaNoCertificado;
    }
    
    public int hashCode(){
        return this.numero.hashCode();
    }
    
    public boolean equals(Object obj){
        
        Inscripcion myInscrip = (Inscripcion) obj;
        
        if (this.numero.equals(myInscrip.getNumero())){
            return true;
        }
        
        return false;
    }
    
}
