package co.poli.edu.vista;


import co.poli.edu.modelo.Simulador;
import co.poli.edu.modelo.SimuladorCentrifugo;
import co.poli.edu.modelo.SimuladorMagnetico;
import co.poli.edu.modelo.SimuladorCuantico;
import co.poli.edu.servicios.ImplementacionOperacionCRUD;

public class Principal {

    // PUNTO 2 — Método polimórfico que recibe parámetro tipo Simulador
    public static void procesarTurno(Simulador s) {
        System.out.println("-- Procesando turno: " + s.getNombre()
                         + " | Costo: $" + s.calcularCosto());
        s.activar();
    }

    // PUNTO 2 — Método polimórfico que retorna tipo Simulador
    public static Simulador crearSimuladorPorDefecto() {
        return new SimuladorCentrifugo("SC-DEF", "CentrífugaDefault", 50.0, 3.0, 1500.0, 4);
    }

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("  CRUD — SIMULADORES DE GRAVEDAD");
        System.out.println("==========================================\n");

        // PUNTO 3 — MAX_TURNOS es atributo final
        System.out.println("Máximo de turnos (atributo final): " + Simulador.MAX_TURNOS);

        // PUNTO 1 — Arreglo tipo supersuperclase con 3 objetos distintos
        Simulador[] simuladores = new Simulador[5];
        simuladores[0] = new SimuladorCentrifugo("SC-01", "Centrífuga Omega", 80.0, 6.5, 3200.0, 6);
        simuladores[1] = new SimuladorMagnetico("SM-01", "MagField Alpha", 60.0, 4.2, 12.5, "Superconductora");
        simuladores[2] = new SimuladorCuantico("SQ-01", "Quantum Zero", 40.0, 2.8, "SUPERPOSICIÓN", 128);
        simuladores[3] = null;
        simuladores[4] = null;

        System.out.println("\n--- PUNTO 1: Sobreescritura de mostrarInfo() ---");
        for (Simulador s : simuladores) {
            if (s != null) {
                System.out.println(s.mostrarInfo());
            }
        }

        System.out.println("\n--- PUNTO 2: Métodos polimórficos ---");
        procesarTurno(simuladores[0]);
        procesarTurno(simuladores[1]);
        Simulador nuevo = crearSimuladorPorDefecto();
        System.out.println("Simulador por defecto: " + nuevo.mostrarInfo());

        // PUNTO 3 — bloquearSimulador() es método final
        System.out.println("\n--- PUNTO 3: Método final bloquearSimulador() ---");
        simuladores[0].bloquearSimulador();
        simuladores[1].bloquearSimulador();
        simuladores[2].bloquearSimulador();

        // PUNTO 3 — SimuladorCuantico es clase final
        System.out.println("\n--- PUNTO 3: Clase final SimuladorCuantico ---");
        SimuladorCuantico sc = (SimuladorCuantico) simuladores[2];
        System.out.println(sc.toString());

        System.out.println("\n--- CRUD ---");
        ImplementacionOperacionCRUD crud = new ImplementacionOperacionCRUD();

        SimuladorCentrifugo sc1 = new SimuladorCentrifugo("SC-01", "Centrífuga Omega", 80.0, 6.5, 3200.0, 6);
        SimuladorMagnetico sm1 = new SimuladorMagnetico("SM-01", "MagField Alpha", 60.0, 4.2, 12.5, "Superconductora");
        SimuladorCuantico sq1 = new SimuladorCuantico("SQ-01", "Quantum Zero", 40.0, 2.8, "SUPERPOSICIÓN", 128);
        SimuladorCentrifugo sc2 = new SimuladorCentrifugo("SC-02", "Centrífuga Beta", 70.0, 5.0, 2800.0, 4);

        System.out.println("\n--- CREAR ---");
        crud.crear(sc1);
        crud.crear(sm1);
        crud.crear(sq1);
        crud.crear(sc2);
        crud.crear(sc1);

        System.out.println("\n--- LISTAR ---");
        crud.listarTodos();

        System.out.println("\n--- CONSULTAR ---");
        crud.consultar("SM-01");
        crud.consultar("XX-99");

        System.out.println("\n--- MODIFICAR ---");
        SimuladorMagnetico smNuevo = new SimuladorMagnetico("SM-01", "MagField ULTRA", 90.0, 8.0, 25.0, "Toroidal");
        crud.modificar("SM-01", smNuevo);
        crud.modificar("XX-99", smNuevo);

        System.out.println("\n--- LISTAR TRAS MODIFICAR ---");
        crud.listarTodos();

        System.out.println("\n--- ELIMINAR ---");
        crud.eliminar("SC-02");
        crud.eliminar("XX-99");

        System.out.println("\n--- LISTAR TRAS ELIMINAR ---");
        crud.listarTodos();

        System.out.println("\nTotal simuladores creados (static): " + Simulador.getTotalSimuladores());
    }
}