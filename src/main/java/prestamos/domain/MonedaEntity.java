package prestamos.domain;

public class MonedaEntity {

    private Integer id;
    private String descripcion;
    private String simbolo;

    public MonedaEntity() {}

    public MonedaEntity(Integer id, String descripcion, String simbolo) {
        this.id = id;
        this.descripcion = descripcion;
        this.simbolo = simbolo;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getSimbolo() { return simbolo; }
    public void setSimbolo(String simbolo) { this.simbolo = simbolo; }
}
