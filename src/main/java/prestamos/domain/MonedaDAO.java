package prestamos.domain;

import java.util.List;

public interface MonedaDAO {

    MonedaEntity buscarPorId(int id) throws Exception;

    List<MonedaEntity> listar() throws Exception;
}
