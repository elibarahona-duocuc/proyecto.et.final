package org.duoc.model;

public class GoletaMision extends ExpedienteMemoria implements Catalogable {

    public static final String TIPO = "Goleta Misión";

    private String campo_especifico_1;
    private String campo_especifico_2;
    private String codigoCatalogo;
    private boolean catalogado;

    public GoletaMision(String codigo_bitacora,
                        String territorio,
                        String comunidad_familia,
                        int anio_registro,
                        double distancia_km,
                        String estado,
                        double costo_estimado,
                        String rut_historiador,
                        String nombre_historiador,
                        String especialidad_historiador,
                        String campo_especifico_1,
                        String campo_especifico_2) {
        super(codigo_bitacora, territorio, comunidad_familia, anio_registro, distancia_km,
                estado, costo_estimado, rut_historiador, nombre_historiador, especialidad_historiador);
        setCampo_especifico_1(campo_especifico_1);
        setCampo_especifico_2(campo_especifico_2);
        this.codigoCatalogo = "CAT-" + codigo_bitacora;
        this.catalogado = false;
    }

    public String getCampo_especifico_1() {
        return campo_especifico_1;
    }

    public void setCampo_especifico_1(String campo_especifico_1) {
        if (campo_especifico_1 == null || campo_especifico_1.isBlank()) {
            throw new IllegalArgumentException("campo_especifico_1 no puede estar vacío.");
        }
        this.campo_especifico_1 = campo_especifico_1.trim();
    }

    public String getCampo_especifico_2() {
        return campo_especifico_2;
    }

    public void setCampo_especifico_2(String campo_especifico_2) {
        if (campo_especifico_2 == null || campo_especifico_2.isBlank()) {
            throw new IllegalArgumentException("campo_especifico_2 no puede estar vacío.");
        }
        this.campo_especifico_2 = campo_especifico_2.trim();
    }

    @Override
    public String getCodigoCatalogo() {
        return codigoCatalogo;
    }

    @Override
    public void setCodigoCatalogo(String codigoCatalogo) {
        if (codigoCatalogo == null || codigoCatalogo.isBlank()) {
            throw new IllegalArgumentException("El código de catálogo no puede estar vacío.");
        }
        this.codigoCatalogo = codigoCatalogo.trim();
    }

    @Override
    public boolean isCatalogado() {
        return catalogado;
    }

    @Override
    public void setCatalogado(boolean catalogado) {
        this.catalogado = catalogado;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularValoracion() {
        return getCosto_estimado() + (getDistancia_km() * 200.0);
    }
}