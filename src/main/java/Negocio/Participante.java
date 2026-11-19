package Negocio;

public class Participante extends Persona{
    
    private String nomEntidad; //nombre de la organización (si aplica)
    private String tipoPob; //vulnerable, general o empresarial
    private String tipComunidad; // Estudiante ufps, docente ufps, externo
    private boolean empresaPublica; // True si es publica, false si es privada
    
    
    public Participante(String nomEntidad, String tipoPob, String tipComunidad, String identificacion, String nombre,
            String correo, String telefono, boolean tipoEmpresa, String rol) {
        super(identificacion, nombre, correo, telefono, rol);
        this.nomEntidad = nomEntidad;
        this.tipoPob = tipoPob;
        this.tipComunidad = tipComunidad;
        this.empresaPublica = tipoEmpresa;
    }

    public Participante() {
    }

    public boolean isEmpresaPublica() {
        return empresaPublica;
    }

    public void setEmpresaPublica(boolean empresaPublica) {
        this.empresaPublica = empresaPublica;
    }
 
    public String getNomEntidad() {
        return nomEntidad;
    }

    public void setNomEntidad(String nomEntidad) {
        this.nomEntidad = nomEntidad;
    }

    public String getTipoPob() {
        return tipoPob;
    }

    public void setTipoPob(String tipoPob) {
        this.tipoPob = tipoPob;
    }

    public String getTipComunidad() {
        return tipComunidad;
    }

    public void setTipComunidad(String tipComunidad) {
        this.tipComunidad = tipComunidad;
    }
     
}


