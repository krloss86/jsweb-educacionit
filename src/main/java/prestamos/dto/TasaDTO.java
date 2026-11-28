package prestamos.dto;

public class TasaDTO {

    private String fechaDesde;
    private String fechaHasta;
    private Integer idMoneda;
    private Double tasa;

    public TasaDTO() {}

    public TasaDTO(String fechaDesde, String fechaHasta, Integer idMoneda, Double tasa) {
        this.fechaDesde = fechaDesde;
        this.fechaHasta = fechaHasta;
        this.idMoneda = idMoneda;
        this.tasa = tasa;
    }

    public String getFechaDesde() { return fechaDesde; }
    public void setFechaDesde(String fechaDesde) { this.fechaDesde = fechaDesde; }

    public String getFechaHasta() { return fechaHasta; }
    public void setFechaHasta(String fechaHasta) { this.fechaHasta = fechaHasta; }

    public Integer getIdMoneda() { return idMoneda; }
    public void setIdMoneda(Integer idMoneda) { this.idMoneda = idMoneda; }

    public Double getTasa() { return tasa; }
    public void setTasa(Double tasa) { this.tasa = tasa; }
}
