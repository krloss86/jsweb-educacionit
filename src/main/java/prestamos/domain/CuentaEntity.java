package prestamos.domain;

public class CuentaEntity {

    private Integer id;
    private String numero;
    private Integer idMoneda;
    private String sucursal;
    private String tipo;
    private Integer idCliente;

    public CuentaEntity() {}

    public CuentaEntity(Integer id, String numero, Integer idMoneda, String sucursal, String tipo, Integer idCliente) {
        this.id = id;
        this.numero = numero;
        this.idMoneda = idMoneda;
        this.sucursal = sucursal;
        this.tipo = tipo;
        this.idCliente = idCliente;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public Integer getIdMoneda() { return idMoneda; }
    public void setIdMoneda(Integer idMoneda) { this.idMoneda = idMoneda; }

    public String getSucursal() { return sucursal; }
    public void setSucursal(String sucursal) { this.sucursal = sucursal; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Integer getIdCliente() { return idCliente; }
    public void setIdCliente(Integer idCliente) { this.idCliente = idCliente; }
}
