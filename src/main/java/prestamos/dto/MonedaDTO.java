package prestamos.dto;

public class MonedaDTO {

    private String descripcion;
    private String simbolo;

    public MonedaDTO() {}

    public MonedaDTO(String descripcion, String simbolo) {
        this.descripcion = descripcion;
        this.simbolo = simbolo;
    }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getSimbolo() { return simbolo; }
    public void setSimbolo(String simbolo) { this.simbolo = simbolo; }
}
