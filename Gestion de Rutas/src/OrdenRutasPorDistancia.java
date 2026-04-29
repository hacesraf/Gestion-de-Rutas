public class OrdenRutasPorDistancia {
    
    public static void ordenar(Ruta[] arr) {
        if (arr == null || arr.length < 2) return;
        quicksort(arr, 0, arr.length - 1);
    }

    private static void quicksort(Ruta[] a, int inicio, int fin) {
        if (inicio >= fin) return;
        
        int p = particion(a, inicio, fin);
        quicksort(a, inicio, p - 1);
        quicksort(a, p + 1, fin);
    }

    private static int particion(Ruta[] a, int inicio, int fin) {
        Ruta pivote = a[fin];
        int i = inicio - 1;
        
        for (int j = inicio; j < fin; j++) {
            if (a[j].getDistancia() <= pivote.getDistancia()) {
                i++;
                Ruta temp = a[i];
                a[i] = a[j];
                a[j] = temp;
            }
        }
        
        Ruta temp = a[i + 1];
        a[i + 1] = a[fin];
        a[fin] = temp;
        return i + 1;
    }
}