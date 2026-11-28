package prestamos.domain;

import java.time.LocalDate;
import java.util.List;

public interface TasaDAO {

    TasaEntity buscarVigente(int idMoneda, LocalDate fecha) throws Exception;

    List<TasaEntity> listar() throws Exception;
}
