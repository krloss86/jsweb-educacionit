package prestamos.domain;

import java.util.List;

import prestamos.dto.ClienteDTO;

public interface ClienteDAO {

    ClienteEntity buscarPorId(int id) throws Exception;

    List<ClienteEntity> listar() throws Exception;

    ClienteEntity crear(ClienteDTO dto) throws Exception;

    ClienteEntity buscarPorNombreApellido(String nombre, String apellido) throws Exception;
}
