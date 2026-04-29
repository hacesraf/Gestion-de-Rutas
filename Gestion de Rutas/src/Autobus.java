public class Autobus {
    private String id;
    private int capacidadPasajeros;
    private double alcanceCombustible;
    private String rutaAsignada;

    public Autobus(String id, int capacidadPasajeros, double alcanceCombustible) {
        this.id = id;
        this.capacidadPasajeros = capacidadPasajeros;
        this.alcanceCombustible = alcanceCombustible;
        this.rutaAsignada = null;
    }

    public String getId() { 
        return id; 
    }
    
    public int getCapacidadPasajeros() { 
        return capacidadPasajeros; 
    }
    
    public double getAlcanceCombustible() { 
        return alcanceCombustible; 
    }
    
    public String getRutaAsignada() { 
        return rutaAsignada; 
    }
    
    public void setRutaAsignada(String ruta) { 
        this.rutaAsignada = ruta; 
    }
    
    public boolean estaDisponible() {
        return rutaAsignada == null;
    }

    @Override
    public String toString() {
        String estado = estaDisponible() ? "DISPONIBLE" : "ASIGNADO";
        return "Autobus[" + id + "] pax=" + capacidadPasajeros + 
               ", fuel=" + alcanceCombustible + "km, " + estado + 
               (rutaAsignada != null ? " (" + rutaAsignada + ")" : "");
    }
}