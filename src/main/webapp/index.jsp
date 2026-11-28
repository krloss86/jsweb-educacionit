<html>
<head>
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@6.0.0-alpha.1/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-B/GM4XqrwHnWXNOWMbloTmrYXZg10cakYGmpfsR/bbzQ6JAJI4ihuyADKLnBgrCe" crossorigin="anonymous">
	<script type="module" src="https://cdn.jsdelivr.net/npm/bootstrap@6.0.0-alpha.1/dist/js/bootstrap.bundle.min.js" integrity="sha384-1a/pXj49ZQ1aHEmrJ+gMw1otqoVsYwlEnlD8mIfY2TV03r20Y0CN7uqx1tQogjPL" crossorigin="anonymous"></script>
	<script src="https://unpkg.com/axios@1.21.1/dist/axios.min.js"></script>
	<script type="text/javascript">
		async function buscar () {
			const response = await fetch('http://localhost:8080/<%=request.getContextPath()%>/producto?codigo=1');
			const producto = await response.json();
			<%//out.println("soy java en html" + Math.random());%>
			document.getElementById('contenido').innerHTML = JSON.stringify(producto);
		} 	
		
		async function buscarAxios () {
			const response = await axios.get('http://localhost:8080/<%=request.getContextPath()%>/producto?codigo=1');
			const producto = response.data;
			<%//out.println("soy java en html" + Math.random());%>
			document.getElementById('contenido').innerHTML = JSON.stringify(producto);
		}
	</script>
</head>
<body>
	<h2>Hello World v3!</h2>
	
	<button onclick="buscarAxios()" class="btn btn-info">Buscar</button>
	<div id="contenido" class="alert alert-info"></div>
		
	
	
	<form action="<%=request.getContextPath()%>/producto" method="POST">
	    <div>
	        <label for="titulo">Titulo:</label>
	        <input type="text" id="titulo" name="titulo" required>
	    </div>
	
	    <div>
	        <label for="codigo">Codigo:</label>
	        <input type="text" id="codigo" name="codigo" required>
	    </div>
	
	    <div>
	        <label for="precio">Precio:</label>
	        <input type="number" id="precio" name="precio" step="0.01" min="0" required>
	    </div>
	
	    <div>
	        <label for="tipo">Tipo:</label>
	        <input type="number" id="tipo" name="tipo" step="1" required>
	    </div>

    	<button type="submit">Enviar</button>
	</form>
	
	<hr/>
	<form action="<%=request.getContextPath()%>/upload" enctype="multipart/form-data" 
		method="POST">
		<input type="file" name="file">
		<button type="submit">Upload</button>
	</form>
</body>
</html>
