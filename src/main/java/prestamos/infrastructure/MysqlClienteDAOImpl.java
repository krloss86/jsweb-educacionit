package prestamos.infrastructure;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import clase6.DbManager;
import prestamos.domain.ClienteDAO;
import prestamos.domain.ClienteEntity;
import prestamos.dto.ClienteDTO;

public class MysqlClienteDAOImpl implements ClienteDAO {

    @Override
    public ClienteEntity buscarPorId(int id) throws Exception {
        Connection conn = DbManager.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement("SELECT id, nombre, apellido FROM clientes WHERE id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new ClienteEntity(rs.getInt("id"), rs.getString("nombre"), rs.getString("apellido"));
            }
            return null;
        } finally {
            DbManager.closeConnection(conn);
        }
    }

    @Override
    public List<ClienteEntity> listar() throws Exception {
        Connection conn = DbManager.getConnection();
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, nombre, apellido FROM clientes");
            List<ClienteEntity> lista = new ArrayList<>();
            while (rs.next()) {
                lista.add(new ClienteEntity(rs.getInt("id"), rs.getString("nombre"), rs.getString("apellido")));
            }
            return lista;
        } finally {
            DbManager.closeConnection(conn);
        }
    }

    @Override
    public ClienteEntity buscarPorNombreApellido(String nombre, String apellido) throws Exception {
        Connection conn = DbManager.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT id, nombre, apellido FROM clientes WHERE nombre = ? AND apellido = ?");
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new ClienteEntity(rs.getInt("id"), rs.getString("nombre"), rs.getString("apellido"));
            }
            return null;
        } finally {
            DbManager.closeConnection(conn);
        }
    }

    @Override
    public ClienteEntity crear(ClienteDTO dto) throws Exception {
        Connection conn = DbManager.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO clientes (nombre, apellido) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, dto.getNombre());
            ps.setString(2, dto.getApellido());
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            keys.next();
            return new ClienteEntity(keys.getInt(1), dto.getNombre(), dto.getApellido());
        } finally {
            DbManager.closeConnection(conn);
        }
    }
}
