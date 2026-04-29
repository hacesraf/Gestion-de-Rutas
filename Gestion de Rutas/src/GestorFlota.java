import java.util.ArrayList;
import java.util.List;

public class GestorFlota {
    private List<Autobus> flota = new ArrayList<>();

    public void registrarAutobus(Autobus a) { 
        flota.add(a); 
    }

    public Autobus[] obtenerArrayFlota() { 
        return flota.toArray(new Autobus[0]); 
    }

    // Ordenar por pasajeros de mayor a menor (descendente)
    public void ordenarPorPasajerosDescendente() {
        if (flota.size() <= 1) return;
        
        Autobus[] arr = obtenerArrayFlota();
        quicksortPasajeros(arr, 0, arr.length - 1);
        
        // Actualizar la lista ordenada
        flota.clear();
        for (Autobus a : arr) {
            flota.add(a);
        }
    }

    private void quicksortPasajeros(Autobus[] arr, int inicio, int fin) {
        if (inicio < fin) {
            int p = particionPasajeros(arr, inicio, fin);
            quicksortPasajeros(arr, inicio, p - 1);
            quicksortPasajeros(arr, p + 1, fin);
        }
    }

    private int particionPasajeros(Autobus[] arr, int inicio, int fin) {
        // Elegir pivote (el último elemento)
        Autobus pivote = arr[fin];
        int i = inicio - 1;
        
        for (int j = inicio; j < fin; j++) {
            // Para orden DESCENDENTE: si tiene MÁS pasajeros que el pivote
            if (arr[j].getCapacidadPasajeros() > pivote.getCapacidadPasajeros()) {
                i++;
                // Intercambiar
                Autobus temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        
        // Poner el pivote en su posición correcta
        Autobus temp = arr[i + 1];
        arr[i + 1] = arr[fin];
        arr[fin] = temp;
        
        return i + 1;
    }

    // Ordenar por combustible de mayor a menor (descendente)
    public void ordenarPorCombustibleDescendente() {
        if (flota.size() <= 1) return;
        
        Autobus[] arr = obtenerArrayFlota();
        quicksortCombustible(arr, 0, arr.length - 1);
        
        // Actualizar la lista ordenada
        flota.clear();
        for (Autobus a : arr) {
            flota.add(a);
        }
    }

    private void quicksortCombustible(Autobus[] arr, int inicio, int fin) {
        if (inicio < fin) {
            int p = particionCombustible(arr, inicio, fin);
            quicksortCombustible(arr, inicio, p - 1);
            quicksortCombustible(arr, p + 1, fin);
        }
    }

    private int particionCombustible(Autobus[] arr, int inicio, int fin) {
        // Elegir pivote (el último elemento)
        Autobus pivote = arr[fin];
        int i = inicio - 1;
        
        for (int j = inicio; j < fin; j++) {
            // Para orden DESCENDENTE: si tiene MÁS combustible que el pivote
            if (arr[j].getAlcanceCombustible() > pivote.getAlcanceCombustible()) {
                i++;
                // Intercambiar
                Autobus temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        
        // Poner el pivote en su posición correcta
        Autobus temp = arr[i + 1];
        arr[i + 1] = arr[fin];
        arr[fin] = temp;
        
        return i + 1;
    }

    // Método para asignar autobús automáticamente (opcional)
    public boolean asignarAutobusARuta(Grafo g, String origen, String destino) {
        double distancia = g.obtenerDistancia(origen, destino);
        if (distancia <= 0) return false;
        
        Autobus mejor = null;
        for (Autobus bus : flota) {
            if (bus.estaDisponible() && bus.getAlcanceCombustible() >= distancia) {
                if (mejor == null || bus.getCapacidadPasajeros() > mejor.getCapacidadPasajeros()) {
                    mejor = bus;
                }
            }
        }
        
        if (mejor != null) {
            mejor.setRutaAsignada(origen + " -> " + destino);
            return true;
        }
        return false;
    }

    // Buscar autobús por ID
    public Autobus buscarAutobusPorId(String id) {
        for (Autobus a : flota) {
            if (a.getId().equalsIgnoreCase(id)) {
                return a;
            }
        }
        return null;
    }

    // Asignar autobús específico a ruta
    public boolean asignarAutobusEspecificoARuta(String idAutobus, Grafo g, String origen, String destino) {
        double distancia = g.obtenerDistancia(origen, destino);
        if (distancia <= 0) {
            System.out.println("Error: No existe ruta entre " + origen + " y " + destino);
            return false;
        }
        
        Autobus bus = buscarAutobusPorId(idAutobus);
        if (bus == null) {
            System.out.println("Error: Autobús con ID '" + idAutobus + "' no encontrado");
            return false;
        }
        
        if (!bus.estaDisponible()) {
            System.out.println("Error: El autobús ya está asignado a otra ruta");
            return false;
        }
        
        if (bus.getAlcanceCombustible() < distancia) {
            System.out.println("Advertencia: El autobús tiene alcance de " + bus.getAlcanceCombustible() + 
                             " km pero la ruta es de " + distancia + " km");
            // Se puede asignar igual si el usuario lo decide
        }
        
        bus.setRutaAsignada(origen + " -> " + destino);
        return true;
    }

    // Listar todos los autobuses
    public List<Autobus> listarAutobuses() { 
        return new ArrayList<>(flota); 
    }

    // Métodos auxiliares para estadísticas
    public int getNumAutobuses() {
        return flota.size();
    }

    public int getNumAutobusesDisponibles() {
        int count = 0;
        for (Autobus bus : flota) {
            if (bus.estaDisponible()) {
                count++;
            }
        }
        return count;
    }

    // Método para probar el ordenamiento (opcional, para debug)
    public void mostrarOrdenamientoPasajeros() {
        System.out.println("\n--- VERIFICACIÓN DE ORDENAMIENTO ---");
        ordenarPorPasajerosDescendente();
        for (Autobus bus : flota) {
            System.out.println("ID: " + bus.getId() + " - Pasajeros: " + bus.getCapacidadPasajeros());
        }
    }
}