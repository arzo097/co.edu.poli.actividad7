package co.poli.edu.modelo;

public final class SimuladorCuantico extends SimuladorGravedad {

    private String estadoCuantico;
    private int qubitsActivos;

    public SimuladorCuantico(String id, String nombre, double capacidad,
                             double nivelGravedad, String estadoCuantico, int qubitsActivos) {
        super(id, nombre, capacidad, nivelGravedad, "CUÁNTICO");
        this.estadoCuantico = estadoCuantico;
        this.qubitsActivos = qubitsActivos;
    }

    public String getEstadoCuantico() { return estadoCuantico; }
    public void setEstadoCuantico(String estadoCuantico) { this.estadoCuantico = estadoCuantico; }
    public int getQubitsActivos() { return qubitsActivos; }
    public void setQubitsActivos(int qubitsActivos) { this.qubitsActivos = qubitsActivos; }

    @Override
    public String mostrarInfo() {
        return "[SimuladorCuántico] " + getNombre()
             + " | " + nivelGravedad + "G"
             + " | Estado: " + estadoCuantico
             + " | Qubits: " + qubitsActivos;
    }

    @Override
    public void activar() {
        System.out.println("Activando cuántico '" + getNombre()
                         + "' — estado: " + estadoCuantico
                         + " | qubits: " + qubitsActivos);
    }

    @Override
    public double calcularCosto() {
        return qubitsActivos * 1200 + nivelGravedad * 300;
    }

    @Override
    public String toString() {
        return "SimuladorCuantico{nombre='" + getNombre()
             + "', estado='" + estadoCuantico
             + "', qubits=" + qubitsActivos + "}";
    }
}