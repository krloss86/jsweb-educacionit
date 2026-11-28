package prestamos.infrastructure;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import clase6.DbManager;
import prestamos.domain.TasaDAO;
import prestamos.domain.TasaEntity;

public class MysqlTasaDAOImpl implements TasaDAO {

    @Override
    public TasaEntity buscarVigente(int idMoneda, LocalDate fecha) throws Exception {
        Connection conn = DbManager.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT id, fecha_desde, fecha_hasta, id_moneda, tasa FROM tasas " +
                "WHERE id_moneda = ? AND fecha_desde <= ? AND fecha_hasta >= ?");
            ps.setInt(1, idMoneda);
            ps.setDate(2, Date.valueOf(fecha));
            ps.setDate(3, Date.valueOf(fecha));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new TasaEntity(
                    rs.getInt("id"),
                    rs.getDate("fecha_desde").toLocalDate(),
                    rs.getDate("fecha_hasta").toLocalDate(),
                    rs.getInt("id_moneda"),
                    rs.getDouble("tasa"));
            }
            return null;
        } finally {
            DbManager.closeConnection(conn);
        }
    }

    @Override
    public List<TasaEntity> listar() throws Exception {
        Connection conn = DbManager.getConnection();
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, fecha_desde, fecha_hasta, id_moneda, tasa FROM tasas");
            List<TasaEntity> lista = new ArrayList<>();
            while (rs.next()) {
                lista.add(new TasaEntity(
                    rs.getInt("id"),
                    rs.getDate("fecha_desde").toLocalDate(),
                    rs.getDate("fecha_hasta").toLocalDate(),
                    rs.getInt("id_moneda"),
                    rs.getDouble("tasa")));
            }
            return lista;
        } finally {
            DbManager.closeConnection(conn);
        }
    }
}
