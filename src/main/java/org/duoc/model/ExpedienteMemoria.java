package org.duoc.model;

/**
 * Datos comunes de todos los expedientes en expediente_memoria.
 */
public abstract class ExpedienteMemoria {

    public static final int ANIO_MINIMO = 1500;
    public static final int ANIO_MAXIMO = 2100;

    private int id;
    private String codigo_bitacora;
    private String territorio;
    private String comunidad_familia;
    private int anio_registro;
    private double distancia_km;
    private String estado;
    private double costo_estimado;
    private String rut_historiador;
    private String nombre_historiador;
    private String especialidad_historiador;

    protected ExpedienteMemoria(String codigo_bitacora,
                                String territorio,
                                String comunidad_familia,
                                int anio_registro,
                                double distancia_km,
                                String estado,
                                double costo_estimado,
                                String rut_historiador,
                                String nombre_historiador,
                                String especialidad_historiador) {
        setCodigo_bitacora(codigo_bitacora);
        setTerritorio(territorio);
        setComunidad_familia(comunidad_familia);
        setAnio_registro(anio_registro);
        setDistancia_km(distancia_km);
        setEstado(estado);
        setCosto_estimado(costo_estimado);
        setRut_historiador(rut_historiador);
        setNombre_historiador(nombre_historiador);
        setEspecialidad_historiador(especialidad_historiador);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }
        this.id = id;
    }

    public String getCodigo_bitacora() {
        return codigo_bitacora;
    }

    public void setCodigo_bitacora(String codigo_bitacora) {
        if (codigo_bitacora == null || codigo_bitacora.isBlank()) {
            throw new IllegalArgumentException("El código de bitácora no puede estar vacío.");
        }
        this.codigo_bitacora = codigo_bitacora.trim();
    }

    public String getTerritorio() {
        return territorio;
    }

    public void setTerritorio(String territorio) {
        if (territorio == null || territorio.isBlank()) {
            throw new IllegalArgumentException("El territorio no puede estar vacío.");
        }
        this.territorio = territorio.trim();
    }

    public String getComunidad_familia() {
        return comunidad_familia;
    }

    public void setComunidad_familia(String comunidad_familia) {
        if (comunidad_familia == null || comunidad_familia.isBlank()) {
            throw new IllegalArgumentException("La comunidad o familia no puede estar vacía.");
        }
        this.comunidad_familia = comunidad_familia.trim();
    }

    public int getAnio_registro() {
        return anio_registro;
    }

    public void setAnio_registro(int anio_registro) {
        if (anio_registro < ANIO_MINIMO || anio_registro > ANIO_MAXIMO) {
            throw new IllegalArgumentException("El año de registro debe estar entre 1500 y 2100.");
        }
        this.anio_registro = anio_registro;
    }

    public double getDistancia_km() {
        return distancia_km;
    }

    public void setDistancia_km(double distancia_km) {
        if (distancia_km < 0) {
            throw new IllegalArgumentException("La distancia en kilómetros no puede ser negativa.");
        }
        this.distancia_km = distancia_km;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException("El estado no puede estar vacío.");
        }
        this.estado = estado.trim();
    }

    public double getCosto_estimado() {
        return costo_estimado;
    }

    public void setCosto_estimado(double costo_estimado) {
        if (costo_estimado < 0) {
            throw new IllegalArgumentException("El costo estimado no puede ser negativo.");
        }
        this.costo_estimado = costo_estimado;
    }

    public String getRut_historiador() {
        return rut_historiador;
    }

    public void setRut_historiador(String rut_historiador) {
        if (rut_historiador == null || rut_historiador.isBlank()) {
            throw new IllegalArgumentException("El RUT del historiador no puede estar vacío.");
        }
        this.rut_historiador = rut_historiador.trim();
    }

    public String getNombre_historiador() {
        return nombre_historiador;
    }

    public void setNombre_historiador(String nombre_historiador) {
        if (nombre_historiador == null || nombre_historiador.isBlank()) {
            throw new IllegalArgumentException("El nombre del historiador no puede estar vacío.");
        }
        this.nombre_historiador = nombre_historiador.trim();
    }

    public String getEspecialidad_historiador() {
        return especialidad_historiador;
    }

    public void setEspecialidad_historiador(String especialidad_historiador) {
        if (especialidad_historiador == null || especialidad_historiador.isBlank()) {
            throw new IllegalArgumentException("La especialidad del historiador no puede estar vacía.");
        }
        this.especialidad_historiador = especialidad_historiador.trim();
    }

    public abstract String getTipo();

    public abstract double calcularValoracion();
}
