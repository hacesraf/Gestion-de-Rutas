public class QuickSort {
    // Esta clase ya no es necesaria porque implementamos QuickSort en GestorFlota
    // pero la dejamos por compatibilidad
    
    public static void ordenarPorPasajeros(Autobus[] arr) {
        if (arr == null || arr.length < 2) return;
        quicksort(arr, 0, arr.length - 1, true);
    }
    
    public static void ordenarPorCombustible(Autobus[] arr) {
        if (arr == null || arr.length < 2) return;
        quicksort(arr, 0, arr.length - 1, false);
    }
    
    private static void quicksort(Autobus[] arr, int inicio, int fin, boolean porPasajeros) {
        if (inicio < fin) {
            int p = particion(arr, inicio, fin, porPasajeros);
            quicksort(arr, inicio, p - 1, porPasajeros);
            quicksort(arr, p + 1, fin, porPasajeros);
        }
    }
    
    private static int particion(Autobus[] arr, int inicio, int fin, boolean porPasajeros) {
        Autobus pivote = arr[fin];
        int i = inicio - 1;
        
        for (int j = inicio; j < fin; j++) {
            boolean condicion;
            if (porPasajeros) {
                condicion = arr[j].getCapacidadPasajeros() <= pivote.getCapacidadPasajeros();
            } else {
                condicion = arr[j].getAlcanceCombustible() <= pivote.getAlcanceCombustible();
            }
            
            if (condicion) {
                i++;
                Autobus temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        
        Autobus temp = arr[i + 1];
        arr[i + 1] = arr[fin];
        arr[fin] = temp;
        return i + 1;
    }
}