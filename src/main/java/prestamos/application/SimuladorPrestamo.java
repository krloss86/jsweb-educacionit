package prestamos.application;

import java.time.LocalDate;
import java.util.List;

import prestamos.domain.ClienteDAO;
import prestamos.domain.ClienteEntity;
import prestamos.domain.CuentaDAO;
import prestamos.domain.CuentaEntity;
import prestamos.domain.MonedaDAO;
import prestamos.domain.MonedaEntity;
import prestamos.domain.TasaDAO;
import prestamos.domain.TasaEntity;
import prestamos.dto.SimulacionResultadoDTO;

public class SimuladorPrestamo {

    private final ClienteDAO clienteDAO;
    private final CuentaDAO cuentaDAO;
    private final MonedaDAO monedaDAO;
    private final TasaDAO tasaDAO;

    public SimuladorPrestamo(ClienteDAO clienteDAO, CuentaDAO cuentaDAO, MonedaDAO monedaDAO, TasaDAO tasaDAO) {
        this.clienteDAO = clienteDAO;
        this.cuentaDAO = cuentaDAO;
        this.monedaDAO = monedaDAO;
        this.tasaDAO = tasaDAO;
    }

    public SimulacionResultadoDTO simular(int idCliente, int idMoneda, double monto, int cantidadCuotas) throws Exception {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a 0");
        }
        if (cantidadCuotas <= 0) {
            throw new IllegalArgumentException("La cantidad de cuotas debe ser mayor a 0");
        }

        ClienteEntity cliente = clienteDAO.buscarPorId(idCliente);
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no existe");
        }

        List<CuentaEntity> cuentas = cuentaDAO.buscarPorCliente(idCliente);
        boolean tieneCuentaEnMoneda = cuentas.stream().anyMatch(c -> c.getIdMoneda().equals(idMoneda));
        if (!tieneCuentaEnMoneda) {
            throw new IllegalArgumentException("El cliente no tiene una cuenta en la moneda seleccionada");
        }

        MonedaEntity moneda = monedaDAO.buscarPorId(idMoneda);
        if (moneda == null) {
            throw new IllegalArgumentException("La moneda no existe");
        }

        TasaEntity tasa = tasaDAO.buscarVigente(idMoneda, LocalDate.now());
        if (tasa == null) {
            throw new IllegalArgumentException("No hay una tasa vigente para la moneda seleccionada");
        }

        double tasaMensual = tasa.getTasa() / 100.0 / 12.0;
        double valorCuota;

        if (tasaMensual == 0) {
            valorCuota = monto / cantidadCuotas;
        } else {
            double factor = Math.pow(1 + tasaMensual, cantidadCuotas);
            valorCuota = monto * (tasaMensual * factor) / (factor - 1);
        }

        double totalAPagar = valorCuota * cantidadCuotas;

        SimulacionResultadoDTO resultado = new SimulacionResultadoDTO();
        resultado.setMontoSolicitado(monto);
        resultado.setTasaAnual(tasa.getTasa());
        resultado.setTasaMensual(Math.round(tasaMensual * 10000.0) / 100.0);
        resultado.setCantidadCuotas(cantidadCuotas);
        resultado.setValorCuota(Math.round(valorCuota * 100.0) / 100.0);
        resultado.setTotalAPagar(Math.round(totalAPagar * 100.0) / 100.0);
        resultado.setMoneda(moneda.getDescripcion());
        resultado.setSimboloMoneda(moneda.getSimbolo());

        return resultado;
    }
}
