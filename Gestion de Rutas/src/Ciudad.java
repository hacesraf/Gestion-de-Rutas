public class Ciudad {
    private String nombre;
    private String estado;

    public Ciudad(String nombre, String estado) {
        this.nombre = nombre;
        this.estado = estado;
    }

    public String getNombre() { 
        return nombre; 
    }
    
    public String getEstado() { 
        return estado; 
    }

    @Override
    public String toString() { 
        return nombre + " (" + estado + ")"; 
    }
}