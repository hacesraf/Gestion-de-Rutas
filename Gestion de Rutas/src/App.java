import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArbolCiudades arbol = new ArbolCiudades();
        Grafo grafo = new Grafo();
        GestorFlota gestor = new GestorFlota();

        System.out.println("=== SISTEMA DE GESTION DE CENTRAL DE AUTOBUSES ===");
        System.out.println("Inicializando sistema...\n");

        while (true) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1) Agregar ciudad");
            System.out.println("2) Crear ruta");
            System.out.println("3) Registrar Autobus");
            System.out.println("4) Asignar autobus a ruta");
            System.out.println("5) Mostrar Ciudades");
            System.out.println("6) Mostrar Red de Rutas");
            System.out.println("7) Mostrar Autobuses Registrados");
            System.out.println("8) Buscar Ciudad");
            System.out.println("9) Consultar distancia entre ciudades");
            System.out.println("10) Salir");
            System.out.print("Seleccione opcion (1-10): ");
            String opt = sc.nextLine().trim();

            try {
                switch (opt) {
                    case "1":
                        System.out.print("Nombre de la ciudad: ");
                        String nombre = sc.nextLine().trim();
                        System.out.print("Estado: ");
                        String estado = sc.nextLine().trim();
                        Ciudad ciudad = new Ciudad(nombre, estado);
                        arbol.insertar(ciudad);
                        grafo.agregarCiudad(ciudad);
                        System.out.println(" Ciudad agregada: " + ciudad);
                        break;
                        
                    case "2":
                        System.out.print("Ciudad origen: ");
                        String origen = sc.nextLine().trim();
                        if (arbol.buscar(origen) == null) {
                            System.out.println(" La ciudad origen no existe.");
                            break;
                        }
                        System.out.print("Ciudad destino: ");
                        String destino = sc.nextLine().trim();
                        if (arbol.buscar(destino) == null) {
                            System.out.println(" La ciudad destino no existe.");
                            break;
                        }
                        System.out.print("Distancia (km): ");
                        String distStr = sc.nextLine().trim();
                        double distancia;
                        try {
                            distancia = Double.parseDouble(distStr);
                            if (distancia <= 0) {
                                System.out.println(" La distancia debe ser positiva.");
                                break;
                            }
                        } catch (Exception e) {
                            System.out.println(" Distancia inválida.");
                            break;
                        }
                        boolean creado = grafo.agregarRutaBidireccional(origen, destino, distancia);
                        System.out.println(creado ? " Ruta creada." : "✗ Error en la ruta.");
                        break;
                        
                    case "3":
                        System.out.print("ID autobús: ");
                        String id = sc.nextLine().trim();
                        System.out.print("Capacidad pasajeros: ");
                        String paxStr = sc.nextLine().trim();
                        int pax;
                        try {
                            pax = Integer.parseInt(paxStr);
                            if (pax <= 0) {
                                System.out.println(" Capacidad inválida.");
                                break;
                            }
                        } catch (Exception e) {
                            System.out.println(" Número inválido.");
                            break;
                        }
                        System.out.print("Alcance combustible (L): ");
                        String fuelStr = sc.nextLine().trim();
                        double fuel;
                        try {
                            fuel = Double.parseDouble(fuelStr);
                            if (fuel <= 0) {
                                System.out.println(" Alcance inválido.");
                                break;
                            }
                        } catch (Exception e) {
                            System.out.println(" Numero invalido.");
                            break;
                        }
                        Autobus autobus = new Autobus(id, pax, fuel);
                        gestor.registrarAutobus(autobus);
                        System.out.println(" Autobus registrado.");
                        break;
                        
                    case "4":
                        System.out.println("\n=== ASIGNAR AUTOBUS ===");
                        
                        List<Autobus> autobuses = gestor.listarAutobuses();
                        if (autobuses.isEmpty()) {
                            System.out.println(" No hay autobuses.");
                            break;
                        }
                        
                        System.out.println("Ordenar por:");
                        System.out.println("1) Pasajeros (menor a mayor)");
                        System.out.println("2) Combustible (menor a mayor)");
                        System.out.print("Opción: ");
                        String orden = sc.nextLine().trim();
                        
                        if (orden.equals("1")) {
                            gestor.ordenarPorPasajerosDescendente();
                        } else if (orden.equals("2")) {
                            gestor.ordenarPorCombustibleDescendente();
                        }
                        
                        System.out.println("\n--- AUTOBUSES ---");
                        int idx = 1;
                        for (Autobus bus : autobuses) {
                            System.out.println(idx + ". " + bus);
                            idx++;
                        }
                        
                        System.out.println("\n--- RUTAS (ordenadas por distancia) ---");
                        List<Ruta> rutasOrdenadas = grafo.obtenerRutasUnicasOrdenadas();
                        if (rutasOrdenadas.isEmpty()) {
                            System.out.println(" No hay rutas.");
                            break;
                        }
                        int ridx = 1;
                        for (Ruta ruta : rutasOrdenadas) {
                            System.out.println(ridx + ". " + ruta);
                            ridx++;
                        }
                        
                        System.out.print("\nNumero del autobus: ");
                        String numStr = sc.nextLine().trim();
                        int num;
                        try {
                            num = Integer.parseInt(numStr);
                            if (num < 1 || num > autobuses.size()) {
                                System.out.println(" Numero invalido.");
                                break;
                            }
                        } catch (Exception e) {
                            System.out.println(" Numero invalido.");
                            break;
                        }
                        
                        Autobus seleccionado = autobuses.get(num - 1);
                        
                        System.out.print("Origen: ");
                        String origenRuta = sc.nextLine().trim();
                        System.out.print("Destino: ");
                        String destinoRuta = sc.nextLine().trim();
                        
                        boolean asignado = gestor.asignarAutobusEspecificoARuta(
                            seleccionado.getId(), grafo, origenRuta, destinoRuta);
                        System.out.println(asignado ? " Asignado." : " Error en asignación.");
                        break;
                        
                    case "5":
                        List<Ciudad> ciudades = arbol.recorridoEnOrden();
                        if (ciudades.isEmpty()) {
                            System.out.println(" No hay ciudades.");
                        } else {
                            System.out.println("--- CIUDADES ---");
                            for (Ciudad c : ciudades) {
                                System.out.println("• " + c);
                            }
                        }
                        break;
                        
                    case "6":
                        grafo.imprimirMatriz();
                        break;
                        
                    case "7":
                        List<Autobus> lista = gestor.listarAutobuses();
                        if (lista.isEmpty()) {
                            System.out.println(" No hay autobuses.");
                        } else {
                            System.out.println("--- AUTOBUSES ---");
                            for (Autobus bus : lista) {
                                System.out.println("• " + bus);
                            }
                        }
                        break;
                        
                    case "8":
                        System.out.print("Ciudad a buscar: ");
                        String q = sc.nextLine().trim();
                        Ciudad encontrada = arbol.buscar(q);
                        System.out.println(encontrada != null ? " Encontrada: " + encontrada : "✗ No encontrada.");
                        break;
                        
                    case "9":
                        System.out.print("Ciudad A: ");
                        String a = sc.nextLine().trim();
                        System.out.print("Ciudad B: ");
                        String b = sc.nextLine().trim();
                        double d = grafo.obtenerDistancia(a, b);
                        if (d > 0) {
                            System.out.println(" Distancia: " + d + " km");
                        } else {
                            System.out.println(" No hay ruta.");
                        }
                        break;
                        
                    case "10":
                        System.out.println("Saliendo...");
                        sc.close();
                        return;
                        
                    default:
                        System.out.println(" Opcion invalida.");
                }
            } catch (Exception ex) {
                System.out.println(" Error: " + ex.getMessage());
            }
        }
    }
}