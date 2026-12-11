// Sprint Review Final - MODO EXPERTO
// El formulario de registro se obtiene de la tabla "html" de la base de datos

document.getElementById("nav-home").addEventListener("click", mostrarHome);
document.getElementById("nav-registrar").addEventListener("click", mostrarRegistrar);
document.getElementById("nav-listado").addEventListener("click", mostrarListado);
document.getElementById("nav-media").addEventListener("click", mostrarMedia);
document.getElementById("tabla-listado").addEventListener("click", accionEncuesta);

function mostrarRegistrar() {
    ocultar();
    document.getElementById("formulario-registrar").style.display = "block";
    cargarFormulario();
}

// Trae el formulario de la BD, lo inserta y, justo después, gestiona sus botones
function cargarFormulario() {
    if (document.getElementById("form-encuesta")) return;     // ya está cargado: no repetir

    const id = document.getElementById("nav-registrar").dataset.idformulario;

    fetch("http://localhost:9999/buscarHtmlPorId?id=" + id, {
        method: "GET",
        headers: { "Content-Type": "application/json" }
    })
    .then(respuesta => {
        if (respuesta.ok) {
            return respuesta.json();
        }
        throw new Error(respuesta.status);
    })
    .then(html => {
        document.getElementById("formulario-registrar").innerHTML += html.contenido;

        document.getElementById("btn-registrar").addEventListener("click", function () {
            registrarEncuesta();
        });
        document.getElementById("btn-limpiar").addEventListener("click", function () {
            limpiarRegistrar();
        });
    })
    .catch(error => {
        console.log(error);
        alert("No se ha podido cargar el formulario");
    });
}

let arrayEncuestas = [];

mostrarHome();      // al abrir: situación inicial


/* ==================== NAVEGACIÓN ==================== */
function ocultar() {
    document.getElementById("vista-home").style.display = "none";
    document.getElementById("formulario-registrar").style.display = "none";
    document.getElementById("vista-listado").style.display = "none";
    document.getElementById("vista-media").style.display = "none";
}

function mostrarHome() {
    ocultar();
    document.getElementById("vista-home").style.display = "block";
}

function mostrarListado() {
    ocultar();
    document.getElementById("vista-listado").style.display = "block";
    cargarEncuestas();
}

function mostrarMedia() {
    ocultar();
    document.getElementById("vista-media").style.display = "block";
    calcularMedia();
}


/* ==================== REGISTRO ==================== */
function registrarEncuesta() {
    const nuevaEncuesta = {
        respuesta: document.getElementById("comentario-encuesta").value.trim(),
        valoracion: document.querySelector("input[name=radioEncuesta]:checked").value
    };

    fetch("http://localhost:9999/crearEncuesta", {
        method: "POST",
        body: JSON.stringify(nuevaEncuesta),
        headers: { "Content-Type": "application/json" }
    })
    .then(respuesta => respuesta.text())
    .then(respuesta => {
        if (respuesta === "Ok") {
            alert("Encuesta guardada");
            document.getElementById("form-encuesta").reset();
        } else {
            alert("No se ha podido registrar la encuesta");
        }
    })
    .catch(error => {
        console.log(error);
        alert("No se ha podido conectar con el servidor");
    });
}

function limpiarRegistrar() {
    document.getElementById("form-encuesta").reset();
}


/* ==================== LISTADO Y ELIMINACIÓN ==================== */
function cargarEncuestas() {
    fetch("http://localhost:9999/buscarTodasLasEncuestas", {
        method: "GET",
        headers: { "Content-Type": "application/json" }
    })
    .then(respuesta => {
        if (respuesta.ok) {
            return respuesta.json();
        }
        throw new Error(respuesta.status);
    })
    .then(encuestas => {
        guardarEncuestas(encuestas);
        pintarEncuestas(encuestas);
    })
    .catch(error => {
        console.log(error);
        alert("No se han podido cargar las encuestas");
    });
}

function guardarEncuestas(encuestas) {
    arrayEncuestas = [];
    for (const encuesta of encuestas) {
        arrayEncuestas.push(encuesta);
    }
}

function pintarEncuestas(encuestas) {
    const contenedor = document.getElementById("tabla-listado");
    contenedor.innerHTML = "";

    if (encuestas.length == 0) {
        contenedor.innerHTML = "<p>No hay encuestas registradas</p>";
        return;
    }

    const tabla = document.createElement("table");
    tabla.className = "table table-hover";
    const thead = document.createElement("thead");
    thead.innerHTML = "<tr><th>Respuesta</th><th>Valoración</th><th>Acciones</th></tr>";
    const tbody = document.createElement("tbody");

    for (const encuesta of encuestas) {
        const fila = document.createElement("tr");

        const tdRespuesta = document.createElement("td");
        tdRespuesta.innerHTML = encuesta.respuesta;

        const tdValoracion = document.createElement("td");
        tdValoracion.innerHTML = encuesta.valoracion;

        const tdAccion = document.createElement("td");
        const botonEliminar = document.createElement("button");
        botonEliminar.type = "button";
        botonEliminar.className = "btn btn-danger";
        botonEliminar.textContent = "Eliminar";
        botonEliminar.dataset.id = encuesta.idEncuesta;
        botonEliminar.dataset.respuesta = encuesta.respuesta;
        botonEliminar.dataset.accion = "eliminar";
        tdAccion.appendChild(botonEliminar);

        fila.append(tdRespuesta, tdValoracion, tdAccion);
        tbody.appendChild(fila);
    }

    tabla.append(thead, tbody);
    contenedor.appendChild(tabla);
}

// Un único listener para todos los botones Eliminar (delegación)
function accionEncuesta(event) {
    if (event.target.tagName != "BUTTON") return;

    const id = event.target.dataset.id;
    const respuesta = event.target.dataset.respuesta;
    const accion = event.target.dataset.accion;

    if (accion == "eliminar") {
        eliminarEncuesta(id, respuesta);
    }
}

function eliminarEncuesta(id, respuestaEncuesta) {
    if (!confirm("¿Seguro que quieres borrar la encuesta: " + respuestaEncuesta + "?")) {
        return;
    }

    fetch("http://localhost:9999/eliminarEncuesta?id=" + id, {
        method: "DELETE"
    })
    .then(respuesta => respuesta.text())
    .then(respuesta => {
        if (respuesta === "Ok") {
            alert("Se ha eliminado correctamente");
            cargarEncuestas();
        } else {
            alert("No se ha podido eliminar la encuesta");
        }
    })
    .catch(error => {
        console.log(error);
        alert("No se ha podido conectar con el servidor");
    });
}


/* ==================== MEDIA ==================== */
function calcularMedia() {
    const capaMedia = document.getElementById("media-encuestas");
    capaMedia.innerHTML = "";

    fetch("http://localhost:9999/buscarTodasLasEncuestas", {
        method: "GET",
        headers: { "Content-Type": "application/json" }
    })
    .then(respuesta => {
        if (respuesta.ok) {
            return respuesta.json();
        }
        throw new Error(respuesta.status);
    })
    .then(encuestas => {
        let total = 0;
        for (const encuesta of encuestas) {
            total += Number(encuesta.valoracion);
        }
        let media = 0;
        if (encuestas.length > 0) {
            media = total / encuestas.length;
        }

        const h1 = document.createElement("h1");
        h1.classList.add("text-primary");
        h1.style.textAlign = "center";
        h1.innerHTML = media.toFixed(1);
        capaMedia.appendChild(h1);
    })
    .catch(error => {
        console.log(error);
        alert("No se han podido cargar las encuestas");
    });
}
