package Negocio;

public class Persona{
    
    private String identificacion;
    private String nombre;
    private String correo;
    private String telefono;
    private String rol; //Participante o Instructor

    public Persona(String identificacion, String nombre, String correo, String telefono, String rolPersona) {
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.rol = rolPersona;
    }

    public Persona() {
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public boolean equals(Object obj){
        
        Persona myP = (Persona) obj; // Casting
        
        if(this.identificacion.equals(myP.getIdentificacion())){
            return true;
        }
        
        return false;
    }

    public int hashCode(){ // valor unico del objeto
        return this.identificacion.hashCode();
    }
}