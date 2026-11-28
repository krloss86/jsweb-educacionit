package prestamos.dto;

public class SimulacionResultadoDTO {

    private Double montoSolicitado;
    private Double tasaAnual;
    private Double tasaMensual;
    private Integer cantidadCuotas;
    private Double valorCuota;
    private Double totalAPagar;
    private String moneda;
    private String simboloMoneda;

    public SimulacionResultadoDTO() {}

    public Double getMontoSolicitado() { return montoSolicitado; }
    public void setMontoSolicitado(Double montoSolicitado) { this.montoSolicitado = montoSolicitado; }

    public Double getTasaAnual() { return tasaAnual; }
    public void setTasaAnual(Double tasaAnual) { this.tasaAnual = tasaAnual; }

    public Double getTasaMensual() { return tasaMensual; }
    public void setTasaMensual(Double tasaMensual) { this.tasaMensual = tasaMensual; }

    public Integer getCantidadCuotas() { return cantidadCuotas; }
    public void setCantidadCuotas(Integer cantidadCuotas) { this.cantidadCuotas = cantidadCuotas; }

    public Double getValorCuota() { return valorCuota; }
    public void setValorCuota(Double valorCuota) { this.valorCuota = valorCuota; }

    public Double getTotalAPagar() { return totalAPagar; }
    public void setTotalAPagar(Double totalAPagar) { this.totalAPagar = totalAPagar; }

    public String getMoneda() { return moneda; }
    public void setMoneda(String moneda) { this.moneda = moneda; }

    public String getSimboloMoneda() { return simboloMoneda; }
    public void setSimboloMoneda(String simboloMoneda) { this.simboloMoneda = simboloMoneda; }
}
