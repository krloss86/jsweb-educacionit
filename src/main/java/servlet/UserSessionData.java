package servlet;

import java.io.Serializable;

public class UserSessionData implements Serializable {

	private static final long serialVersionUID = 1L;
	private Integer clienteId;
	private String clienteNombre;
	private String clienteApellido;

	public UserSessionData(Integer clienteId, String clienteNombre, String clienteApellido) {
		this.clienteNombre = clienteNombre;
		this.clienteApellido = clienteApellido;
		this.clienteId = clienteId;
	}

	public String getClienteNombre() {
		return clienteNombre;
	}

	public String getClienteApellido() {
		return clienteApellido;
	}
	
	public Integer getClienteId() {
		return clienteId;
	}
	
	public String getClienteNombreCompleto() {
		return clienteNombre + " " + clienteApellido;
	}
}
