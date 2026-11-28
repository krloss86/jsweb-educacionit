package prestamos.infrastructure;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import clase6.DbManager;
import prestamos.domain.CuentaDAO;
import prestamos.domain.CuentaEntity;
import prestamos.dto.CuentaDTO;

public class MysqlCuentaDAOImpl implements CuentaDAO {

    @Override
    public List<CuentaEntity> buscarPorCliente(int idCliente) throws Exception {
        Connection conn = DbManager.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT id, numero, id_moneda, sucursal, tipo, id_cliente FROM cuentas WHERE id_cliente = ?");
            ps.setInt(1, idCliente);
            ResultSet rs = ps.executeQuery();
            List<CuentaEntity> lista = new ArrayList<>();
            while (rs.next()) {
                lista.add(new CuentaEntity(
                    rs.getInt("id"), rs.getString("numero"), rs.getInt("id_moneda"),
                    rs.getString("sucursal"), rs.getString("tipo"), rs.getInt("id_cliente")));
            }
            return lista;
        } finally {
            DbManager.closeConnection(conn);
        }
    }

    @Override
    public CuentaEntity crear(CuentaDTO dto) throws Exception {
        Connection conn = DbManager.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO cuentas (numero, id_moneda, sucursal, tipo, id_cliente) VALUES (?, ?, ?, ?, ?)",
                Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, dto.getNumero());
            ps.setInt(2, dto.getIdMoneda());
            ps.setString(3, dto.getSucursal());
            ps.setString(4, dto.getTipo());
            ps.setInt(5, dto.getIdCliente());
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            keys.next();
            return new CuentaEntity(keys.getInt(1), dto.getNumero(), dto.getIdMoneda(),
                dto.getSucursal(), dto.getTipo(), dto.getIdCliente());
        } finally {
            DbManager.closeConnection(conn);
        }
    }
}
