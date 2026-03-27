package co.poli.edu.servicios;


import co.poli.edu.modelo.Simulador;

public interface OperacionCRUD {

    void crear(Simulador simulador);

    Simulador consultar(String id);

    boolean modificar(String id, Simulador nuevoSimulador);

    boolean eliminar(String id);

    void listarTodos();
}