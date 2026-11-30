// Práctica 6: Biblioteca DAW
// Nombre:
// Hora de inicio:
// Hora de fin:

/* ==================== LISTENERS ==================== */
document.getElementById("navInicio").addEventListener("click", mostrarPortada);
document.getElementById("navCatalogo").addEventListener("click", mostrarCatalogo);
document.getElementById("navNuevo").addEventListener("click", mostrarNuevo);
document.getElementById("navPrestamos").addEventListener("click", mostrarPrestamo);
document.getElementById("catalogo").addEventListener("click", accionCatalogo);            // un único listener para Editar y Prestar
document.getElementById("btnGuardarLibro").addEventListener("click", guardarLibro);
document.getElementById("btnCancelar").addEventListener("click", cancelarLibro);
document.getElementById("btnPrestar").addEventListener("click", confirmarPrestamo);
document.getElementById("tablaPrestamos").addEventListener("click", accionPrestamos);    // un único listener para los Devolver

let arrayLibros = [];   // objetos Libro (global: lo usan editar, prestar y la lista de préstamos)

mostrarPortada();       // al abrir: solo la portada


/* ==================== NAVEGACIÓN ==================== */
function ocultar() {
    document.getElementById("portada").style.display = "none";
    document.getElementById("capaCatalogo").style.display = "none";
    document.getElementById("formLibro").style.display = "none";
    document.getElementById("formPrestamo").style.display = "none";
    document.getElementById("capaPrestamos").style.display = "none";
}

function quitarResalto() {
    const navs = document.querySelectorAll(".nav-link");
    for (const nav of navs) {
        nav.classList.remove("text-warning");
        nav.classList.add("text-white");
    }
}

function resaltar(id) {
    quitarResalto();
    const nav = document.getElementById(id);
    nav.classList.remove("text-white");
    nav.classList.add("text-warning");
}

function mostrarPortada() {
    ocultar();
    document.getElementById("portada").style.display = "block";
    resaltar("navInicio");
}

function mostrarCatalogo() {
    ocultar();
    document.getElementById("capaCatalogo").style.display = "block";
    resaltar("navCatalogo");
    mostrarLibros();
}

function mostrarNuevo() {
    ocultar();
    limpiarFormularioLibro();      // siempre vacío y con el título "Nuevo libro"
    document.getElementById("formLibro").style.display = "block";
    resaltar("navNuevo");
}

function mostrarPrestamo() {
    ocultar();
    document.getElementById("capaPrestamos").style.display = "block";
    resaltar("navPrestamos");
    cargarPrestamos();
}


/* ==================== MENSAJES (SweetAlert) ==================== */
function mensajeExito(titulo) {
    Swal.fire({ title: titulo, icon: "success" });
}

function mensajeAviso(texto) {
    Swal.fire({ title: "Revisa los datos", text: texto, icon: "warning" });
}

function mensajeError(texto) {
    Swal.fire({ title: "Error", text: texto, icon: "error" });
}


/* ==================== CATÁLOGO ==================== */
function mostrarLibros() {
    fetch("http://localhost:9999/buscarLibros", {
        method: "GET",
        headers: { "Content-Type": "application/json" }
    })
    .then(respuesta => {
        if (respuesta.ok) {
            return respuesta.json();
        }
        throw new Error(respuesta.status);
    })
    .then(datos => {
        guardarLibros(datos);
        pintarCatalogo(arrayLibros);
    })
    .catch(error => {
        console.log(error);
        mensajeError("No se han podido cargar los libros");
    });
}

// Convierte los libros del servidor en objetos Libro y los guarda en el array global
function guardarLibros(datos) {
    arrayLibros = [];      // vaciar antes, para que no se dupliquen
    for (const libro of datos) {
        arrayLibros.push(new Libro(libro.idLibro, libro.titulo, libro.autor, libro.genero, libro.ejemplares));
    }
}

function pintarCatalogo(libros) {
    const catalogo = document.getElementById("catalogo");
    catalogo.innerHTML = "";

    if (libros.length == 0) {
        catalogo.innerHTML = "<p>No hay libros en el catálogo</p>";
        return;
    }

    for (const libro of libros) {
        // Estructura de la tarjeta
        const columna = document.createElement("div");
        columna.classList.add("col-md-4");
        const tarjeta = document.createElement("div");
        tarjeta.classList.add("card");
        const interior = document.createElement("div");
        interior.classList.add("card-body");

        // 1. Título, autor y género
        const titulo = document.createElement("h5");
        titulo.classList.add("card-title");
        titulo.innerHTML = libro.getTitulo();

        const autor = document.createElement("p");
        autor.innerHTML = libro.getAutor();

        const genero = document.createElement("span");
        genero.classList.add("badge", "bg-secondary", "me-1");
        genero.innerHTML = libro.getGenero();

        interior.append(titulo, autor, genero);

        // 2. Botón Prestar (se crea antes del if para poder desactivarlo)
        const botonPrestar = document.createElement("button");
        botonPrestar.type = "button";
        botonPrestar.textContent = "Prestar";
        botonPrestar.className = "btn btn-primary";
        botonPrestar.dataset.id = libro.getIdLibro();
        botonPrestar.dataset.accion = "prestar";

        // 3. Agotado: después del género
        if (libro.estaAgotado()) {
            const agotado = document.createElement("span");
            agotado.classList.add("badge", "bg-danger");
            agotado.innerHTML = "Agotado";
            interior.appendChild(agotado);
            botonPrestar.disabled = true;
        }

        // 4. Ejemplares
        const ejemplares = document.createElement("p");
        ejemplares.classList.add("mt-2");
        ejemplares.innerHTML = "Ejemplares: " + libro.getEjemplares();
        interior.appendChild(ejemplares);

        // 5. Botón Editar
        const botonEditar = document.createElement("button");
        botonEditar.type = "button";
        botonEditar.textContent = "Editar";
        botonEditar.className = "btn btn-warning me-2";
        botonEditar.dataset.id = libro.getIdLibro();
        botonEditar.dataset.accion = "editar";

        // 6. Botones al final, y todo a su sitio
        interior.append(botonEditar, botonPrestar);
        tarjeta.appendChild(interior);
        columna.appendChild(tarjeta);
        catalogo.appendChild(columna);
    }
}

// Un único listener para todos los botones de las tarjetas
function accionCatalogo(event) {
    if (event.target.tagName != "BUTTON") return;

    const id = event.target.dataset.id;          // ¿de qué libro?
    const accion = event.target.dataset.accion;  // ¿qué botón?

    if (accion == "editar") {
        editarLibro(id);
    } else if (accion == "prestar") {
        abrirPrestamo(id);
    }
}


/* ==================== ALTA Y EDICIÓN DE LIBROS ==================== */
// Deja el formulario como "Nuevo libro": vacío y sin id
function limpiarFormularioLibro() {
    document.getElementById("formLibro").reset();
    document.getElementById("idLibro").value = "";      // reset() no vacía los hidden
    document.getElementById("tituloFormulario").innerHTML = "Nuevo libro";
}

// PASO 1 de editar: solo rellena el formulario (el envío lo hace guardarLibro)
function editarLibro(id) {
    mostrarNuevo();
    document.getElementById("tituloFormulario").innerHTML = "Editar libro";

    const libro = arrayLibros.find(l => l.getIdLibro() == id);
    document.getElementById("idLibro").value = libro.getIdLibro();
    document.getElementById("titulo").value = libro.getTitulo();
    document.getElementById("autor").value = libro.getAutor();
    document.getElementById("genero").value = libro.getGenero();
    document.getElementById("ejemplares").value = libro.getEjemplares();
}

function validarLibro() {
    const titulo = document.getElementById("titulo").value.trim();
    const autor = document.getElementById("autor").value.trim();
    const genero = document.getElementById("genero").value;
    const ejemplares = document.getElementById("ejemplares").value.trim();

    if (titulo.length < 2) {
        mensajeAviso("El título debe tener al menos 2 caracteres");
        return false;
    }
    if (autor == "") {
        mensajeAviso("El autor no puede estar vacío");
        return false;
    }
    if (genero == "") {
        mensajeAviso("Debes elegir un género");
        return false;
    }
    if (!/^\d+$/.test(ejemplares)) {          // entero >= 0 (y no vacío)
        mensajeAviso("Los ejemplares deben ser un número entero mayor o igual que 0");
        return false;
    }
    return true;
}

// Datos del formulario con los nombres del servidor (sin el id)
function leerFormularioLibro() {
    return {
        titulo: document.getElementById("titulo").value.trim(),
        autor: document.getElementById("autor").value.trim(),
        genero: document.getElementById("genero").value,
        ejemplares: Number(document.getElementById("ejemplares").value)
    };
}

// PASO 2: botón Guardar → POST si es nuevo, PUT si se está editando
function guardarLibro() {
    if (validarLibro() == false) {
        return;
    }

    const id = document.getElementById("idLibro").value;
    if (id == "") {
        crearLibro();
    } else {
        actualizarLibro(id);
    }
}

function crearLibro() {
    const nuevoLibro = leerFormularioLibro();          // sin idLibro: lo pone la base de datos

    fetch("http://localhost:9999/crearLibro", {
        method: "POST",
        body: JSON.stringify(nuevoLibro),
        headers: { "Content-Type": "application/json" }
    })
    .then(respuesta => respuesta.text())
    .then(respuesta => {
        if (respuesta === "Ok") {
            mensajeExito("Libro creado");
            limpiarFormularioLibro();
            mostrarCatalogo();
        } else {
            mensajeError("No se ha podido crear el libro");
        }
    })
    .catch(error => {
        console.log(error);
        mensajeError("No se ha podido conectar con el servidor");
    });
}

function actualizarLibro(id) {
    const libroEditado = leerFormularioLibro();
    libroEditado.idLibro = Number(id);                 // en el PUT sí hace falta el id

    fetch("http://localhost:9999/actualizarLibro", {
        method: "PUT",
        body: JSON.stringify(libroEditado),
        headers: { "Content-Type": "application/json" }
    })
    .then(respuesta => respuesta.text())
    .then(respuesta => {
        if (respuesta === "Ok") {
            mensajeExito("Libro actualizado");
            limpiarFormularioLibro();
            mostrarCatalogo();
        } else {
            mensajeError("No se ha podido actualizar el libro");
        }
    })
    .catch(error => {
        console.log(error);
        mensajeError("No se ha podido conectar con el servidor");
    });
}

function cancelarLibro() {
    limpiarFormularioLibro();
    mostrarCatalogo();
}


/* ==================== PRÉSTAMO ==================== */
function abrirPrestamo(id) {
    ocultar();
    resaltar("navCatalogo");
    document.getElementById("formPrestamo").reset();
    document.getElementById("formPrestamo").style.display = "block";

    // Desplegable: solo libros con ejemplares (se ve el título, el valor es el id)
    const select = document.getElementById("libroPrestamo");
    select.innerHTML = "";
    for (const libro of arrayLibros) {
        if (!libro.estaAgotado()) {
            const opcion = document.createElement("option");
            opcion.innerHTML = libro.getTitulo();
            opcion.value = libro.getIdLibro();
            select.appendChild(opcion);
        }
    }
    select.value = id;       // deja seleccionado el libro de la tarjeta pulsada
}

function validacionPrestamo() {
    const socio = document.getElementById("socio").value.trim();
    const fechaPrestamo = document.getElementById("fechaPrestamo").value;

    if (socio.length < 3) {
        mensajeAviso("El nombre del socio debe tener al menos 3 caracteres");
        return false;
    }
    if (fechaPrestamo == "") {
        mensajeAviso("Debes elegir la fecha del préstamo");
        return false;
    }
    return true;
}

function confirmarPrestamo() {
    if (validacionPrestamo() == false) {
        return;
    }

    const nuevoPrestamo = {
        idLibro: Number(document.getElementById("libroPrestamo").value),
        nombreSocio: document.getElementById("socio").value.trim(),
        fechaPrestamo: document.getElementById("fechaPrestamo").value
    };

    // 1º FETCH: crear el préstamo
    fetch("http://localhost:9999/crearPrestamo", {
        method: "POST",
        body: JSON.stringify(nuevoPrestamo),
        headers: { "Content-Type": "application/json" }
    })
    .then(respuesta => respuesta.text())
    .then(respuesta => {
        if (respuesta === "Ok") {
            // Solo si se ha creado: resto un ejemplar al libro y lo guardo (2º FETCH)
            const libro = arrayLibros.find(l => l.getIdLibro() == nuevoPrestamo.idLibro);
            libro.prestar();
            guardarEjemplares(libro, "Préstamo registrado");
        } else {
            mensajeError("No se ha podido registrar el préstamo");
        }
    })
    .catch(error => {
        console.log(error);
        mensajeError("No se ha podido conectar con el servidor");
    });
}

// PUT con los ejemplares nuevos del libro (lo usan prestar y devolver)
function guardarEjemplares(libro, textoExito) {
    fetch("http://localhost:9999/actualizarLibro", {
        method: "PUT",
        body: JSON.stringify(libro.aObjeto()),           // aObjeto(): un Libro con # daría "{}"
        headers: { "Content-Type": "application/json" }
    })
    .then(respuesta => respuesta.text())
    .then(respuesta => {
        if (respuesta === "Ok") {
            mensajeExito(textoExito);
            document.getElementById("formPrestamo").reset();
            mostrarPrestamo();          // va a la lista y la vuelve a cargar
        } else {
            mensajeError("No se han podido actualizar los ejemplares del libro");
        }
    })
    .catch(error => {
        console.log(error);
        mensajeError("No se ha podido conectar con el servidor");
    });
}


/* ==================== LISTA DE PRÉSTAMOS ==================== */
// GET de préstamos y, dentro, GET de libros (para poner el título en vez del id)
function cargarPrestamos() {
    fetch("http://localhost:9999/buscarPrestamos", {
        method: "GET",
        headers: { "Content-Type": "application/json" }
    })
    .then(respuesta => {
        if (respuesta.ok) {
            return respuesta.json();
        }
        throw new Error(respuesta.status);
    })
    .then(prestamos => {
        fetch("http://localhost:9999/buscarLibros", {
            method: "GET",
            headers: { "Content-Type": "application/json" }
        })
        .then(respuesta => {
            if (respuesta.ok) {
                return respuesta.json();
            }
            throw new Error(respuesta.status);
        })
        .then(libros => {
            guardarLibros(libros);           // arrayLibros al día (también si no se ha pasado por el catálogo)
            pintarPrestamos(prestamos);
        })
        .catch(error => {
            console.log(error);
            mensajeError("No se han podido cargar los libros");
        });
    })
    .catch(error => {
        console.log(error);
        mensajeError("No se han podido cargar los préstamos");
    });
}

// "2026-11-20" → "20/11/2026"
function formatearFecha(fecha) {
    const partes = fecha.split("-");
    return partes[2] + "/" + partes[1] + "/" + partes[0];
}

function pintarPrestamos(prestamos) {
    const contenedor = document.getElementById("tablaPrestamos");
    contenedor.innerHTML = "";

    if (prestamos.length == 0) {
        contenedor.innerHTML = "<p>No hay préstamos registrados</p>";
        return;
    }

    const tabla = document.createElement("table");
    tabla.className = "table table-striped align-middle";
    const thead = document.createElement("thead");
    thead.className = "table-dark";
    thead.innerHTML = "<tr><th>Libro</th><th>Socio</th><th>Fecha</th><th>Estado</th><th>Acción</th></tr>";
    const tbody = document.createElement("tbody");

    for (const prestamo of prestamos) {
        const libro = arrayLibros.find(l => l.getIdLibro() == prestamo.idLibro);
        const fila = document.createElement("tr");

        const tdLibro = document.createElement("td");
        tdLibro.innerHTML = libro ? libro.getTitulo() : "(libro eliminado)";

        const tdSocio = document.createElement("td");
        tdSocio.innerHTML = prestamo.nombreSocio;

        const tdFecha = document.createElement("td");
        tdFecha.innerHTML = formatearFecha(prestamo.fechaPrestamo);

        const tdEstado = document.createElement("td");
        const estado = document.createElement("span");
        const tdAccion = document.createElement("td");

        if (prestamo.devuelto) {
            estado.className = "badge bg-success";
            estado.innerHTML = "Devuelto";
        } else {
            estado.className = "badge bg-danger";
            estado.innerHTML = "Pendiente";

            const boton = document.createElement("button");
            boton.type = "button";
            boton.className = "btn btn-sm btn-outline-success";
            boton.textContent = "Devolver";
            boton.dataset.id = prestamo.idPrestamo;     // qué préstamo
            boton.dataset.libro = prestamo.idLibro;     // de qué libro (para sumarle el ejemplar)
            tdAccion.appendChild(boton);
        }
        tdEstado.appendChild(estado);

        fila.append(tdLibro, tdSocio, tdFecha, tdEstado, tdAccion);
        tbody.appendChild(fila);
    }

    tabla.append(thead, tbody);
    contenedor.appendChild(tabla);
}

// Un único listener para todos los botones Devolver
function accionPrestamos(event) {
    if (event.target.tagName != "BUTTON") return;

    const idPrestamo = event.target.dataset.id;
    const idLibro = event.target.dataset.libro;
    const libro = arrayLibros.find(l => l.getIdLibro() == idLibro);

    Swal.fire({
        title: "¿Devolver el libro?",
        text: libro ? libro.getTitulo() : "",
        icon: "question",
        showCancelButton: true,
        confirmButtonText: "Sí, devolver",
        cancelButtonText: "Cancelar"
    })
    .then(resultado => {
        if (!resultado.isConfirmed) return;

        // 1º: marcar el préstamo como devuelto
        fetch("http://localhost:9999/devolverPrestamo?idPrestamo=" + idPrestamo, {
            method: "PUT"
        })
        .then(respuesta => respuesta.text())
        .then(respuesta => {
            if (respuesta === "Ok") {
                // 2º: sumar un ejemplar al libro y guardarlo
                libro.devolver();
                guardarEjemplares(libro, "Libro devuelto");
            } else {
                mensajeError("No se ha podido devolver el préstamo");
            }
        })
        .catch(error => {
            console.log(error);
            mensajeError("No se ha podido conectar con el servidor");
        });
    });
}
