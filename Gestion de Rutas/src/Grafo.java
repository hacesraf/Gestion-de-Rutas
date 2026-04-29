import java.util.ArrayList;
import java.util.List;

public class Grafo {
    private List<Ciudad> ciudades = new ArrayList<>();
    private double[][] matriz;
    private List<Ruta> rutas = new ArrayList<>();
    private static final double SIN_CONEXION = -1.0;

    public Grafo() { 
        matriz = new double[0][0]; 
    }

    public void agregarCiudad(Ciudad c) {
        ciudades.add(c);
        int n = ciudades.size();
        double[][] nueva = new double[n][n];
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                nueva[i][j] = SIN_CONEXION;
            }
        }
        
        for (int i = 0; i < matriz.length && i < n; i++) {
            for (int j = 0; j < matriz[i].length && j < n; j++) {
                nueva[i][j] = matriz[i][j];
            }
        }
        matriz = nueva;
    }

    public boolean agregarRutaBidireccional(String a, String b, double distancia) {
        int i = indiceDe(a);
        int j = indiceDe(b);
        if (i == -1 || j == -1 || i == j) return false;
        
        matriz[i][j] = distancia;
        matriz[j][i] = distancia;
        
        Ciudad ca = ciudades.get(i);
        Ciudad cb = ciudades.get(j);
        rutas.add(new Ruta(ca, cb, distancia));
        return true;
    }

    public double obtenerDistancia(String a, String b) {
        int i = indiceDe(a);
        int j = indiceDe(b);
        if (i == -1 || j == -1) return SIN_CONEXION;
        return matriz[i][j];
    }

    public int indiceDe(String nombre) {
        for (int i = 0; i < ciudades.size(); i++) {
            if (ciudades.get(i).getNombre().equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }

    public void imprimirMatriz() {
        if (ciudades.isEmpty()) {
            System.out.println("No hay ciudades.");
            return;
        }
        
        System.out.print("        ");
        for (Ciudad c : ciudades) {
            String nombreCorto = c.getNombre().length() > 8 ? 
                c.getNombre().substring(0, 8) : c.getNombre();
            System.out.printf("%-10s", nombreCorto);
        }
        System.out.println();
        
        for (int i = 0; i < ciudades.size(); i++) {
            String nombreCorto = ciudades.get(i).getNombre().length() > 8 ? 
                ciudades.get(i).getNombre().substring(0, 8) : ciudades.get(i).getNombre();
            System.out.printf("%-8s", nombreCorto);
            
            for (int j = 0; j < ciudades.size(); j++) {
                if (matriz[i][j] == SIN_CONEXION) {
                    System.out.printf("%-10s", "---");
                } else {
                    System.out.printf("%-10.1f", matriz[i][j]);
                }
            }
            System.out.println();
        }
    }

    public List<Ruta> obtenerRutasUnicasOrdenadas() {
        if (rutas.isEmpty()) return new ArrayList<>();
        
        List<Ruta> unicas = new ArrayList<>();
        for (Ruta r : rutas) {
            boolean existe = false;
            for (Ruta u : unicas) {
                if ((r.getOrigen().equals(u.getOrigen()) && r.getDestino().equals(u.getDestino())) ||
                    (r.getOrigen().equals(u.getDestino()) && r.getDestino().equals(u.getOrigen()))) {
                    existe = true;
                    break;
                }
            }
            if (!existe) unicas.add(r);
        }
        
        Ruta[] arr = unicas.toArray(new Ruta[0]);
        OrdenRutasPorDistancia.ordenar(arr);
        
        List<Ruta> resultado = new ArrayList<>();
        for (Ruta r : arr) resultado.add(r);
        return resultado;
    }

    public List<Ruta> listarRutas() {
        return new ArrayList<>(rutas);
    }

    public int getNumCiudades() {
        return ciudades.size();
    }

    public int getNumRutas() {
        return rutas.size();
    }
}