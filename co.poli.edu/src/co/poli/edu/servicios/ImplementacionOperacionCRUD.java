package co.poli.edu.servicios;


import co.poli.edu.modelo.Simulador;

public class ImplementacionOperacionCRUD implements OperacionCRUD {

    private Simulador[] simuladores;
    private int capacidad;

    public ImplementacionOperacionCRUD() {
        this.capacidad = 2;
        this.simuladores = new Simulador[capacidad];
    }

    @Override
    public void crear(Simulador simulador) {
        if (simulador == null) {
            System.out.println("  [CREAR] Error: el simulador no puede ser null.");
            return;
        }
        for (Simulador s : simuladores) {
            if (s != null && s.getId().equals(simulador.getId())) {
                System.out.println("  [CREAR] Error: ya existe un simulador con ID '"
                                 + simulador.getId() + "'.");
                return;
            }
        }
        for (int i = 0; i < simuladores.length; i++) {
            if (simuladores[i] == null) {
                simuladores[i] = simulador;
                System.out.println("  [CREAR] Simulador '" + simulador.getNombre()
                                 + "' insertado en posición " + i + ".");
                return;
            }
        }
        capacidad++;
        Simulador[] nuevo = new Simulador[capacidad];
        for (int i = 0; i < simuladores.length; i++) {
            nuevo[i] = simuladores[i];
        }
        nuevo[capacidad - 1] = simulador;
        simuladores = nuevo;
        System.out.println("  [CREAR] Arreglo lleno. Expandido a tamaño " + capacidad
                         + ". Simulador '" + simulador.getNombre()
                         + "' insertado en posición " + (capacidad - 1) + ".");
    }

    @Override
    public Simulador consultar(String id) {
        if (id == null || id.isEmpty()) {
            System.out.println("  [CONSULTAR] Error: el ID no puede estar vacío.");
            return null;
        }
        for (Simulador s : simuladores) {
            if (s != null && s.getId().equals(id)) {
                System.out.println("  [CONSULTAR] Encontrado → " + s.mostrarInfo());
                return s;
            }
        }
        System.out.println("  [CONSULTAR] No se encontró simulador con ID '" + id + "'.");
        return null;
    }

    @Override
    public boolean modificar(String id, Simulador nuevoSimulador) {
        if (id == null || nuevoSimulador == null) {
            System.out.println("  [MODIFICAR] Error: ID o simulador nulo.");
            return false;
        }
        for (int i = 0; i < simuladores.length; i++) {
            if (simuladores[i] != null && simuladores[i].getId().equals(id)) {
                simuladores[i] = nuevoSimulador;
                System.out.println("  [MODIFICAR] Simulador con ID '" + id
                                 + "' reemplazado por '" + nuevoSimulador.getNombre() + "'.");
                return true;
            }
        }
        System.out.println("  [MODIFICAR] No se encontró simulador con ID '" + id + "'.");
        return false;
    }

    @Override
    public boolean eliminar(String id) {
        if (id == null || id.isEmpty()) {
            System.out.println("  [ELIMINAR] Error: el ID no puede estar vacío.");
            return false;
        }
        for (int i = 0; i < simuladores.length; i++) {
            if (simuladores[i] != null && simuladores[i].getId().equals(id)) {
                System.out.println("  [ELIMINAR] Simulador '" + simuladores[i].getNombre()
                                 + "' eliminado.");
                simuladores[i] = null;
                return true;
            }
        }
        System.out.println("  [ELIMINAR] No se encontró simulador con ID '" + id + "'.");
        return false;
    }

    @Override
    public void listarTodos() {
        System.out.println("  [LISTAR] Capacidad actual del arreglo: " + simuladores.length);
        boolean hayAlguno = false;
        for (int i = 0; i < simuladores.length; i++) {
            if (simuladores[i] != null) {
                System.out.println("  [" + i + "] " + simuladores[i].mostrarInfo()
                                 + " | Costo: $" + simuladores[i].calcularCosto());
                hayAlguno = true;
            } else {
                System.out.println("  [" + i + "] (vacío)");
            }
        }
        if (!hayAlguno) {
            System.out.println("  No hay simuladores registrados.");
        }
    }
}