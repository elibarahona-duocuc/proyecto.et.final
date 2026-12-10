package org.duoc.model;

public class DespojoTerritorial extends ExpedienteMemoria {

    public static final String TIPO = "Despojo Territorial";

    private String campo_especifico_1;
    private String gravedad_impacto;

    public DespojoTerritorial(String codigo_bitacora,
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
                              String gravedad_impacto) {
        super(codigo_bitacora, territorio, comunidad_familia, anio_registro, distancia_km,
                estado, costo_estimado, rut_historiador, nombre_historiador, especialidad_historiador);
        setCampo_especifico_1(campo_especifico_1);
        setGravedad_impacto(gravedad_impacto);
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

    public String getGravedad_impacto() {
        return gravedad_impacto;
    }

    public void setGravedad_impacto(String gravedad_impacto) {
        if (gravedad_impacto == null || gravedad_impacto.isBlank()) {
            throw new IllegalArgumentException("gravedad_impacto no puede estar vacío.");
        }
        this.gravedad_impacto = gravedad_impacto.trim();
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularValoracion() {
        return getCosto_estimado() + (getDistancia_km() * 150.0);
    }
}
