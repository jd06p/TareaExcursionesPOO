package cl.duoc.excursiones.dao;

import cl.duoc.excursiones.conexion.ConexionBD;
import cl.duoc.excursiones.model.Excursion;
import cl.duoc.excursiones.model.Kayak;
import cl.duoc.excursiones.model.Trekking;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExcursionDAOJDBC implements ExcursionDAO {
    private static final int ID_TIPO_TREKKING = 1;
    private static final int ID_TIPO_KAYAK = 2;

    @Override
    public List<Excursion> obtenerTodos() throws PersistenciaException {
        String sql = "SELECT id, id_tipo, codigo, participantes, distancia_km,"
                + "desnivel_metros, guia_bilingue, seguro_incluido, duracion_horas"
                + "FROM excursion ORDER BY id";

        List<Excursion> lista = new ArrayList<>();

        try (Connection conn = ConexionBD.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()){
            while (rs.next()){
                int id = rs.getInt("id");
                int idTipo = rs.getInt("id_tipo");
                String codigo = rs.getString("codigo");
                int participantes = rs.getInt("participantes");
                double distanciaKm = rs.getDouble("distancia_km");

                Excursion excursion;
                if(idTipo == ID_TIPO_TREKKING){
                    double desnivelMetros = rs.getDouble("desnivel_metros");
                    boolean guiaBilingue = rs.getInt("guia_bilingue") == 1;
                    boolean seguroIncluido = rs.getInt("seguro_incluido") == 1;

                    excursion = new Trekking(
                            codigo, participantes, distanciaKm,
                            desnivelMetros, guiaBilingue, seguroIncluido
                    );

                } else if (idTipo == ID_TIPO_KAYAK) {
                    double duracionHoras = rs.getDouble("duracion_horas");

                    excursion = new Kayak(
                            codigo, participantes, distanciaKm,
                            duracionHoras
                    );

                }else {
                    throw new PersistenciaException("Tipo de excursion desconocido en la base de datos: " + idTipo);
                }
                excursion.setId(id);
                lista.add(excursion);

            }
            return lista;
        }catch(SQLException e){
            throw new PersistenciaException("No fue posible obtener las excursiones:"+ e.getMessage(), e );
        }
    }

    @Override
    public void insertar(Excursion excursion) throws PersistenciaException {
        if(excursion == null){
            throw new PersistenciaException("No se puede agregar una excursion nula");
        }

        String sql = "INSERT INTO excursion"
                + "(id_tipo, codigo, participantes, distancia_km,"
                + "desnivel_metros, guia_bilingue, seguro_incluido, duracion_horas"
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, new String[]{"id"})){

            ps.setString(2, excursion.getCodigo());
            ps.setInt(3, excursion.getParticipantes());
            ps.setDouble(4, excursion.getDistanciaKm());

            if (excursion instanceof Trekking trekking ){
                ps.setInt(1, ID_TIPO_TREKKING);
                ps.setDouble(5, trekking.getDesnivelMetros());
                ps.setInt(6, trekking.isGuiaBilingue() ? 1:0);
                ps.setInt(7, trekking.isSeguroIncluido() ?  1:0);
                ps.setNull(8, Types.NUMERIC);
            }else if (excursion instanceof Kayak kayak ){
                ps.setInt(1, ID_TIPO_KAYAK);
                ps.setNull(5, Types.NUMERIC);
                ps.setNull(6, Types.NUMERIC);
                ps.setNull(7, Types.NUMERIC);
                ps.setDouble(8, kayak.getDuracionHoras());
            }else {
                throw new PersistenciaException("Tipo de excursion no soportador:"+ excursion.getClass().getSimpleName());
            }

            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()){
                if (keys.next()){
                    excursion.setId(keys.getInt(1));
                }
            }


        }catch(SQLException e){
            throw new PersistenciaException("No fue posible insertar la excursion:" + e.getMessage(), e);
        }

    }

    @Override
    public void actualizar(Excursion excursion) throws PersistenciaException {

        // Validar que la excursion no sea nula
        if (excursion == null) {
            throw new PersistenciaException(
                    "No se puede actualizar una excursion nula");
        }

        // Validar que tenga un identificador valido
        if (excursion.getId() <= 0) {
            throw new PersistenciaException(
                    "No se puede actualizar una excursion sin identificador valido");
        }

        // Sentencia SQL parametrizada
        String sql = "UPDATE excursion SET "
                + "id_tipo = ?, "
                + "codigo = ?, "
                + "participantes = ?, "
                + "distancia_km = ?, "
                + "desnivel_metros = ?, "
                + "guia_bilingue = ?, "
                + "seguro_incluido = ?, "
                + "duracion_horas = ? "
                + "WHERE id = ?";


        // Abrir la conexion y preparar la sentencia SQL
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {


            // Asignar los atributos comunes
            ps.setString(2, excursion.getCodigo());
            ps.setInt(3, excursion.getParticipantes());
            ps.setDouble(4, excursion.getDistanciaKm());


            // Asignar los atributos especificos segun el tipo
            if (excursion instanceof Trekking trekking) {

                ps.setInt(1, ID_TIPO_TREKKING);
                ps.setDouble(5, trekking.getDesnivelMetros());
                ps.setInt(6, trekking.isGuiaBilingue() ? 1 : 0);
                ps.setInt(7, trekking.isSeguroIncluido() ? 1 : 0);
                ps.setNull(8, Types.NUMERIC);

            } else if (excursion instanceof Kayak kayak) {

                ps.setInt(1, ID_TIPO_KAYAK);
                ps.setNull(5, Types.NUMERIC);
                ps.setNull(6, Types.NUMERIC);
                ps.setNull(7, Types.NUMERIC);
                ps.setDouble(8, kayak.getDuracionHoras());

            } else {

                throw new PersistenciaException(
                        "No fue posible actualizar: tipo de excursion no soportado");

            }

            // Asignar el identificador del registro a actualizar
            ps.setInt(9, excursion.getId());

            // Ejecutar la actualizacion
            int filasAfectadas = ps.executeUpdate();

            // Verificar que el registro exista
            if (filasAfectadas == 0) {
                throw new PersistenciaException(
                        "No fue posible actualizar: no existe una excursion con el ID "
                                + excursion.getId());
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible actualizar la excursion.", e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

        // Validar que el identificador sea valido
        if (id <= 0) {
            throw new PersistenciaException(
                    "No se puede eliminar una excursion sin identificador valido");
        }

        // Sentencia SQL parametrizada
        String sql = "DELETE FROM excursion WHERE id = ?";

        // Abrir la conexion y preparar la sentencia SQL
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Asignar el identificador del registro
            ps.setInt(1, id);

            // Ejecutar la eliminacion
            int filasAfectadas = ps.executeUpdate();

            // Verificar que el registro exista
            if (filasAfectadas == 0) {
                throw new PersistenciaException(
                        "No fue posible eliminar: no existe una excursion con el ID "
                                + id);
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible eliminar la excursion.", e);
        }
    }
}
