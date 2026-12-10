package org.duoc.dao;

import java.util.List;
import org.duoc.model.ExpedienteMemoria;

/**
 * Contrato de acceso a datos para los expedientes históricos en MemoriaAustral1880.
 */
public interface ExpedienteDAO {

    List<ExpedienteMemoria> obtenerTodos() throws PersistenciaException;

    void insertar(ExpedienteMemoria expediente) throws PersistenciaException;

    void actualizar(ExpedienteMemoria expediente) throws PersistenciaException;

    void eliminar(int id) throws PersistenciaException;
}
