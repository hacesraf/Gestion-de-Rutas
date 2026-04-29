import java.util.ArrayList;
import java.util.List;

public class ArbolCiudades {
    private class Nodo {
        Ciudad ciudad;
        Nodo izquierda, derecha;
        Nodo(Ciudad c) { 
            ciudad = c; 
        }
    }

    private Nodo raiz;

    public void insertar(Ciudad c) { 
        raiz = insertarRec(raiz, c); 
    }

    private Nodo insertarRec(Nodo nodo, Ciudad c) {
        if (nodo == null) return new Nodo(c);
        
        int cmp = c.getNombre().compareToIgnoreCase(nodo.ciudad.getNombre());
        if (cmp < 0) {
            nodo.izquierda = insertarRec(nodo.izquierda, c);
        } else if (cmp > 0) {
            nodo.derecha = insertarRec(nodo.derecha, c);
        }
        return nodo;
    }

    public Ciudad buscar(String nombre) {
        return buscarRec(raiz, nombre);
    }

    private Ciudad buscarRec(Nodo nodo, String nombre) {
        if (nodo == null) return null;
        
        int cmp = nombre.compareToIgnoreCase(nodo.ciudad.getNombre());
        if (cmp == 0) return nodo.ciudad;
        if (cmp < 0) return buscarRec(nodo.izquierda, nombre);
        return buscarRec(nodo.derecha, nombre);
    }

    public List<Ciudad> recorridoEnOrden() {
        List<Ciudad> lista = new ArrayList<>();
        inOrderRec(raiz, lista);
        return lista;
    }

    private void inOrderRec(Nodo nodo, List<Ciudad> lista) {
        if (nodo == null) return;
        inOrderRec(nodo.izquierda, lista);
        lista.add(nodo.ciudad);
        inOrderRec(nodo.derecha, lista);
    }

    public int contarCiudades() {
        return contarRec(raiz);
    }

    private int contarRec(Nodo nodo) {
        if (nodo == null) return 0;
        return 1 + contarRec(nodo.izquierda) + contarRec(nodo.derecha);
    }
}