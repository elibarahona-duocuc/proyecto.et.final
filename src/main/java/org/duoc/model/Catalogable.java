package org.duoc.model;

/**
 * Comportamiento de los registros que pueden catalogarse o clasificarse
 * dentro del archivo histórico de MemoriaAustral1880.
 */
public interface Catalogable {

    /** @return código de catálogo o clasificación asignado al registro. */
    String getCodigoCatalogo();

    /** @param codigoCatalogo código de catálogo o clasificación a asignar. */
    void setCodigoCatalogo(String codigoCatalogo);

    /** @return true si el registro se encuentra catalogado y verificado. */
    boolean isCatalogado();

    /** @param catalogado estado de catalogación del registro. */
    void setCatalogado(boolean catalogado);
}
