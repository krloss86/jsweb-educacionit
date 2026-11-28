package prestamos.infrastructure;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import clase6.DbManager;
import prestamos.domain.MonedaDAO;
import prestamos.domain.MonedaEntity;

public class MysqlMonedaDAOImpl implements MonedaDAO {

    @Override
    public MonedaEntity buscarPorId(int id) throws Exception {
        Connection conn = DbManager.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement("SELECT id, descripcion, simbolo FROM monedas WHERE id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new MonedaEntity(rs.getInt("id"), rs.getString("descripcion"), rs.getString("simbolo"));
            }
            return null;
        } finally {
            DbManager.closeConnection(conn);
        }
    }

    @Override
    public List<MonedaEntity> listar() throws Exception {
        Connection conn = DbManager.getConnection();
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, descripcion, simbolo FROM monedas");
            List<MonedaEntity> lista = new ArrayList<>();
            while (rs.next()) {
                lista.add(new MonedaEntity(rs.getInt("id"), rs.getString("descripcion"), rs.getString("simbolo")));
            }
            return lista;
        } finally {
            DbManager.closeConnection(conn);
        }
    }
}
