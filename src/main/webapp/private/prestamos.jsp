<%@page import="java.util.Iterator"%>
<%@page import="servlet.USER_SESSION_ENUM"%>
<%@page import="servlet.UserSessionData"%>

<%    
    UserSessionData userSessionData = (UserSessionData) session.getAttribute(USER_SESSION_ENUM.USER_DATA.name());    
    //no recomiendo escribir logica, mas alla de la de presentacion.
%>
<html>
<head>
    <title>Simulador de Prestamos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@6.0.0-alpha.1/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-B/GM4XqrwHnWXNOWMbloTmrYXZg10cakYGmpfsR/bbzQ6JAJI4ihuyADKLnBgrCe" crossorigin="anonymous">
    <script type="module" src="https://cdn.jsdelivr.net/npm/bootstrap@6.0.0-alpha.1/dist/js/bootstrap.bundle.min.js" integrity="sha384-1a/pXj49ZQ1aHEmrJ+gMw1otqoVsYwlEnlD8mIfY2TV03r20Y0CN7uqx1tQogjPL" crossorigin="anonymous"></script>
    
    <script type="text/javascript">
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

        window.onload = function() {
            cargarClientes();
            cargarMonedas();
        };
    </script>
</head>
<body>
    <div class="container mt-4">
        <div class="d-flex justify-content-between align-items-center">
            <h2>Simulador de Prestamos</h2>
            <div>
                <span class="me-3">Hola, <strong><%= userSessionData.getClienteNombreCompleto() %></strong></span>
                <a href="<%=request.getContextPath()%>/login?action=logout" class="btn btn-outline-secondary btn-sm">Cerrar sesion</a>
            </div>
        </div>
        <hr/>

        <div class="row">
            <div class="col-md-6">
                <div class="mb-3">
                    <label for="cliente" class="form-label">Cliente:</label>
                    <select id="cliente" class="form-select" onchange="cargarCuentas()">
                        <option value="">-- Seleccione --</option>
                    </select>
                </div>

                <div id="cuentas" class="mb-3"></div>

                <div class="mb-3">
                    <label for="moneda" class="form-label">Moneda:</label>
                    <select id="moneda" class="form-select">
                        <option value="">-- Seleccione --</option>
                    </select>
                </div>

                <div class="mb-3">
                    <label for="monto" class="form-label">Monto:</label>
                    <input type="number" id="monto" class="form-control" step="0.01" min="1" placeholder="Ingrese el monto">
                </div>

                <div class="mb-3">
                    <label for="cuotas" class="form-label">Cantidad de cuotas:</label>
                    <input type="number" id="cuotas" class="form-control" step="1" min="1" max="360" placeholder="Ej: 12">
                </div>

                <button onclick="simular()" class="btn btn-primary">Simular Prestamo</button>
            </div>

            <div class="col-md-6">
                <div id="resultado"></div>
            </div>
            
            <button onclick="window.location.href='<%=request.getContextPath()%>/dispatcher?atr=valor'" class="btn btn-secondary mt-3">
            	Usar Dispathcer
           	</button>
        </div>
    </div>
</body>
</html>
