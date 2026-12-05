//extraje el javascript de la jsp, ahora ver como pasarle los datos de la sesion al js, para que pueda cargar el select de clientes y cuentas
const BASE = '<%=request.getContextPath()%>';

const CLIENTE_SESION_ID = <%= userSessionData.getClienteId() %>;
const CLIENTE_SESION_NOMBRE = '<%= userSessionData.getClienteNombreCompleto() %> ';

async function cargarClientes() {
    const resp = await fetch(BASE + '/api/cliente');
    const clientes = await resp.json();
    const select = document.getElementById('cliente');
    select.innerHTML = '<option value="">-- Seleccione --</option>';
    clientes.forEach(c => {
        const selected = (c.id === CLIENTE_SESION_ID) ? ' selected' : '';
        select.innerHTML += '<option value="' + c.id + '"' + selected + '>' + c.nombre + ' ' + c.apellido + '</option>';
    });
    if (CLIENTE_SESION_ID) {
        cargarCuentas();
    }
}

async function cargarMonedas() {
    const resp = await fetch(BASE + '/api/moneda');
    const monedas = await resp.json();
    const select = document.getElementById('moneda');
    select.innerHTML = '<option value="">-- Seleccione --</option>';
    monedas.forEach(m => {
        select.innerHTML += '<option value="' + m.id + '">' + m.descripcion + ' (' + m.simbolo + ')</option>';
    });
}

async function cargarCuentas() {
    const idCliente = document.getElementById('cliente').value;
    const divCuentas = document.getElementById('cuentas');
    if (!idCliente) {
        divCuentas.innerHTML = '';
        return;
    }
    const resp = await fetch(BASE + '/api/cuenta?idCliente=' + idCliente);
    const cuentas = await resp.json();
    if (cuentas.length === 0) {
        divCuentas.innerHTML = '<div class="alert alert-warning">El cliente no tiene cuentas</div>';
        return;
    }
    let html = '<table class="table table-sm table-bordered"><thead><tr><th>Numero</th><th>Sucursal</th><th>Tipo</th><th>Moneda ID</th></tr></thead><tbody>';
    cuentas.forEach(c => {
        html += '<tr><td>' + c.numero + '</td><td>' + c.sucursal + '</td><td>' + c.tipo + '</td><td>' + c.idMoneda + '</td></tr>';
    });
    html += '</tbody></table>';
    divCuentas.innerHTML = html;
}

async function simular() {
    const idCliente = document.getElementById('cliente').value;
    const idMoneda = document.getElementById('moneda').value;
    const monto = document.getElementById('monto').value;
    const cuotas = document.getElementById('cuotas').value;

    if (!idCliente || !idMoneda || !monto || !cuotas) {
        alert('Complete todos los campos');
        return;
    }

    const params = new URLSearchParams();
    params.append('idCliente', idCliente);
    params.append('idMoneda', idMoneda);
    params.append('monto', monto);
    params.append('cuotas', cuotas);

    const resp = await fetch(BASE + '/api/simulacion', {
        method: 'POST',
        headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
        body: params.toString()
    });

    const divResultado = document.getElementById('resultado');

    if (!resp.ok) {
        const err = await resp.json();
        divResultado.innerHTML = '<div class="alert alert-danger">' + err.error + '</div>';
        return;
    }

    const r = await resp.json();
    divResultado.innerHTML =
        '<div class="card"><div class="card-body">' +
        '<h5 class="card-title">Resultado de la Simulacion</h5>' +
        '<table class="table">' +
        '<tr><td>Monto solicitado</td><td>' + r.simboloMoneda + ' ' + r.montoSolicitado.toFixed(2) + '</td></tr>' +
        '<tr><td>Moneda</td><td>' + r.moneda + '</td></tr>' +
        '<tr><td>Tasa anual</td><td>' + r.tasaAnual + '%</td></tr>' +
        '<tr><td>Tasa mensual</td><td>' + r.tasaMensual + '%</td></tr>' +
        '<tr><td>Cantidad de cuotas</td><td>' + r.cantidadCuotas + '</td></tr>' +
        '<tr><td><strong>Valor de cuota</strong></td><td><strong>' + r.simboloMoneda + ' ' + r.valorCuota.toFixed(2) + '</strong></td></tr>' +
        '<tr><td><strong>Total a pagar</strong></td><td><strong>' + r.simboloMoneda + ' ' + r.totalAPagar.toFixed(2) + '</strong></td></tr>' +
        '</table></div></div>';
}