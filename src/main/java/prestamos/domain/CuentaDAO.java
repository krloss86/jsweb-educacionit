package prestamos.domain;

import java.util.List;

import prestamos.dto.CuentaDTO;

public interface CuentaDAO {

    List<CuentaEntity> buscarPorCliente(int idCliente) throws Exception;

    CuentaEntity crear(CuentaDTO dto) throws Exception;
}
