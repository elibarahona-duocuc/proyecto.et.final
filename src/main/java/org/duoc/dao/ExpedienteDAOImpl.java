package org.duoc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import org.duoc.conexion.ConexionBD;
import org.duoc.model.DespojoTerritorial;
import org.duoc.model.ExpedienteMemoria;
import org.duoc.model.GoletaMision;
import org.duoc.model.TestimonioSupervivencia;

public class ExpedienteDAOImpl implements ExpedienteDAO {

    private static final int TIPO_DESPOJO = 1;
    private static final int TIPO_TESTIMONIO = 2;
    private static final int TIPO_GOLETA = 3;

    @Override
    public List<ExpedienteMemoria> obtenerTodos() throws PersistenciaException {
        String sql = """
                SELECT id, id_tipo, codigo_bitacora, territorio, comunidad_familia,
                       anio_registro, distancia_km, estado, costo_estimado,
                       rut_historiador, nombre_historiador, especialidad_historiador,
                       campo_especifico_1, campo_especifico_2,
                       gravedad_impacto, lengua_originaria
                FROM expediente_memoria
                ORDER BY id
                """;

        List<ExpedienteMemoria> lista = new ArrayList<>();

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                int id_tipo = rs.getInt("id_tipo");
                String codigo_bitacora = rs.getString("codigo_bitacora");
                String territorio = rs.getString("territorio");
                String comunidad_familia = rs.getString("comunidad_familia");
                int anio_registro = rs.getInt("anio_registro");
                double distancia_km = rs.getDouble("distancia_km");
                String estado = rs.getString("estado");
                double costo_estimado = rs.getDouble("costo_estimado");
                String rut_historiador = rs.getString("rut_historiador");
                String nombre_historiador = rs.getString("nombre_historiador");
                String especialidad_historiador = rs.getString("especialidad_historiador");

                ExpedienteMemoria expediente;
                if (id_tipo == TIPO_DESPOJO) {
                    expediente = new DespojoTerritorial(
                            codigo_bitacora,
                            territorio,
                            comunidad_familia,
                            anio_registro,
                            distancia_km,
                            estado,
                            costo_estimado,
                            rut_historiador,
                            nombre_historiador,
                            especialidad_historiador,
                            rs.getString("campo_especifico_1"),
                            rs.getString("gravedad_impacto")
                    );
                } else if (id_tipo == TIPO_TESTIMONIO) {
                    expediente = new TestimonioSupervivencia(
                            codigo_bitacora,
                            territorio,
                            comunidad_familia,
                            anio_registro,
                            distancia_km,
                            estado,
                            costo_estimado,
                            rut_historiador,
                            nombre_historiador,
                            especialidad_historiador,
                            rs.getString("campo_especifico_1"),
                            rs.getString("lengua_originaria")
                    );
                } else {
                    expediente = new GoletaMision(
                            codigo_bitacora,
                            territorio,
                            comunidad_familia,
                            anio_registro,
                            distancia_km,
                            estado,
                            costo_estimado,
                            rut_historiador,
                            nombre_historiador,
                            especialidad_historiador,
                            rs.getString("campo_especifico_1"),
                            rs.getString("campo_especifico_2")
                    );
                }
                expediente.setId(id);
                lista.add(expediente);
            }
            return lista;

        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible obtener los expedientes desde la base de datos.", e);
        }
    }

    @Override
    public void insertar(ExpedienteMemoria expediente) throws PersistenciaException {
        String sql = """
                INSERT INTO expediente_memoria (id_tipo, codigo_bitacora, territorio, comunidad_familia,
                                                anio_registro, distancia_km, estado, costo_estimado,
                                                rut_historiador, nombre_historiador, especialidad_historiador,
                                                campo_especifico_1, campo_especifico_2,
                                                gravedad_impacto, lengua_originaria)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            rellenarParametros(ps, expediente);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    expediente.setId(keys.getInt(1));
                } else {
                    throw new SQLException("No se obtuvo el identificador generado del expediente.");
                }
            }

        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible registrar el expediente en la base de datos.", e);
        }
    }

    @Override
    public void actualizar(ExpedienteMemoria expediente) throws PersistenciaException {
        String sql = """
                UPDATE expediente_memoria
                SET id_tipo = ?, codigo_bitacora = ?, territorio = ?, comunidad_familia = ?,
                    anio_registro = ?, distancia_km = ?, estado = ?, costo_estimado = ?,
                    rut_historiador = ?, nombre_historiador = ?, especialidad_historiador = ?,
                    campo_especifico_1 = ?, campo_especifico_2 = ?,
                    gravedad_impacto = ?, lengua_originaria = ?
                WHERE id = ?
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            rellenarParametros(ps, expediente);
            ps.setInt(16, expediente.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible actualizar el expediente.", e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM expediente_memoria WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible eliminar el expediente.", e);
        }
    }

    private void rellenarParametros(PreparedStatement ps, ExpedienteMemoria expediente) throws SQLException {
        ps.setString(2, expediente.getCodigo_bitacora());
        ps.setString(3, expediente.getTerritorio());
        ps.setString(4, expediente.getComunidad_familia());
        ps.setInt(5, expediente.getAnio_registro());
        ps.setDouble(6, expediente.getDistancia_km());
        ps.setString(7, expediente.getEstado());
        ps.setDouble(8, expediente.getCosto_estimado());
        ps.setString(9, expediente.getRut_historiador());
        ps.setString(10, expediente.getNombre_historiador());
        ps.setString(11, expediente.getEspecialidad_historiador());

        if (expediente instanceof DespojoTerritorial despojo) {
            ps.setInt(1, TIPO_DESPOJO);
            ps.setString(12, despojo.getCampo_especifico_1());
            ps.setNull(13, Types.VARCHAR);
            ps.setString(14, despojo.getGravedad_impacto());
            ps.setNull(15, Types.VARCHAR);
        } else if (expediente instanceof TestimonioSupervivencia testimonio) {
            ps.setInt(1, TIPO_TESTIMONIO);
            ps.setString(12, testimonio.getCampo_especifico_1());
            ps.setNull(13, Types.VARCHAR);
            ps.setNull(14, Types.VARCHAR);
            ps.setString(15, testimonio.getLengua_originaria());
        } else if (expediente instanceof GoletaMision goleta) {
            ps.setInt(1, TIPO_GOLETA);
            ps.setString(12, goleta.getCampo_especifico_1());
            ps.setString(13, goleta.getCampo_especifico_2());
            ps.setNull(14, Types.VARCHAR);
            ps.setNull(15, Types.VARCHAR);
        } else {
            throw new SQLException("Tipo de expediente no soportado: " + expediente.getClass().getName());
        }
    }
}
