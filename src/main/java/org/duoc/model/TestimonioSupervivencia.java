package org.duoc.model;

public class TestimonioSupervivencia extends ExpedienteMemoria {

    public static final String TIPO = "Testimonio Supervivencia";

    private String campo_especifico_1;
    private String lengua_originaria;

    public TestimonioSupervivencia(String codigo_bitacora,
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
                                   String lengua_originaria) {
        super(codigo_bitacora, territorio, comunidad_familia, anio_registro, distancia_km,
                estado, costo_estimado, rut_historiador, nombre_historiador, especialidad_historiador);
        setCampo_especifico_1(campo_especifico_1);
        setLengua_originaria(lengua_originaria);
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

    public String getLengua_originaria() {
        return lengua_originaria;
    }

    public void setLengua_originaria(String lengua_originaria) {
        if (lengua_originaria == null || lengua_originaria.isBlank()) {
            throw new IllegalArgumentException("lengua_originaria no puede estar vacía.");
        }
        this.lengua_originaria = lengua_originaria.trim();
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularValoracion() {
        return getCosto_estimado() + (getDistancia_km() * 120.0);
    }
}
