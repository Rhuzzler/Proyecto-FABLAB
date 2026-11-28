package Negocio;

public class Participante extends Persona{
    
    private String nomEntidad; //nombre de la organización (si aplica)
    private String tipoPob; //vulnerable, general o empresarial
    private String tipComunidad; // Estudiante ufps, docente ufps, externo (Vinculacion)
    private boolean empresaPublica; // True si es publica, false si es privada
    
    
    public Participante(String nombre, String identificacion, String correo, String telefono, String rol,
            String tipoPob, String tipoComu, String nomEntidad, boolean tipoEmpresa) {
        super(identificacion, nombre, correo, telefono, rol);
        this.nomEntidad = nomEntidad;
        this.tipoPob = tipoPob;
        this.tipComunidad = tipoComu;
        this.empresaPublica = tipoEmpresa;
    }

    public Participante(String nombre, String id, String correo, String telefono, String rol, String tipoPoblacion, String tipoComunidad) {
        super(id, nombre, correo, telefono, rol);
        this.tipoPob = tipoPoblacion;
        this.tipComunidad = tipoComunidad;
        this.nomEntidad = "No aplica";
        this.empresaPublica = false;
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


