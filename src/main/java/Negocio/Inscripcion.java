package Negocio;

public class Inscripcion {

    private String numero;
    private String fechaInscripcion;
    private Participante myParticipante;
    private Curso myCurso;
    private double porcentajeAsistencia;
    private double notaFinal;
    private String estado; // Inscrito, Retirado, Aprobado, No aprobado
    private boolean certificado;
    private String causaNoCertificado; // motivo si no se certifica

    public Inscripcion(String numero, String fechaInscripcion,
            Participante myParticipante, Curso myCurso){
        this.numero = numero;
        this.fechaInscripcion = fechaInscripcion;
        this.myParticipante = myParticipante;
        this.myCurso = myCurso;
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

    public Curso getMyCurso(){
        return myCurso;
    }

    public void setMyCurso(Curso myCurso){
        this.myCurso = myCurso;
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
        return false;
    }

    // Determina si el participante obtiene certificado (asistencia >= 80% y nota >= 3.0)
    public boolean verificarCertificacion(){
        return false;
    }

    // Devuelve la causa por la cual el participante no fue certificado
    public String darCausaNoCertificado(){
        return "";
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
