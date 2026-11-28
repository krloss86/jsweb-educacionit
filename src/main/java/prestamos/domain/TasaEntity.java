package prestamos.domain;

import java.time.LocalDate;

public class TasaEntity {

    private Integer id;
    private LocalDate fechaDesde;
    private LocalDate fechaHasta;
    private Integer idMoneda;
    private Double tasa;

    public TasaEntity() {}

    public TasaEntity(Integer id, LocalDate fechaDesde, LocalDate fechaHasta, Integer idMoneda, Double tasa) {
        this.id = id;
        this.fechaDesde = fechaDesde;
        this.fechaHasta = fechaHasta;
        this.idMoneda = idMoneda;
        this.tasa = tasa;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public LocalDate getFechaDesde() { return fechaDesde; }
    public void setFechaDesde(LocalDate fechaDesde) { this.fechaDesde = fechaDesde; }

    public LocalDate getFechaHasta() { return fechaHasta; }
    public void setFechaHasta(LocalDate fechaHasta) { this.fechaHasta = fechaHasta; }

    public Integer getIdMoneda() { return idMoneda; }
    public void setIdMoneda(Integer idMoneda) { this.idMoneda = idMoneda; }

    public Double getTasa() { return tasa; }
    public void setTasa(Double tasa) { this.tasa = tasa; }
}
