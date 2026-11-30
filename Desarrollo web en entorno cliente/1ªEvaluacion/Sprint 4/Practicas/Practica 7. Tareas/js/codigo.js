// Práctica 7: Tareas DAW
// Nombre:
// Hora de inicio:
// Hora de fin:
document.getElementById("navInicio").addEventListener("click", mostrarInicio);
document.getElementById("navNueva").addEventListener("click", mostrarNuevaTarea);
document.getElementById("navTareas").addEventListener("click", mostrarMisTareas);
document.getElementById("btnGuardar").addEventListener("click", guardarTarea);
document.getElementById("tablaTareas").addEventListener("click", accionTarea);
document.getElementById("filtroPrioridad").addEventListener("change", filtrarTareas)




mostrarInicio();

let arrayTareas=[];
function ocultar(){
    document.getElementById("portada").style.display="none";
    document.getElementById("formTarea").style.display="none";
    document.getElementById("capaTareas").style.display="none";
}

function filtrarTareas(){
    const selPrioridad=document.getElementById("filtroPrioridad").value;
    let arrayFiltradoTarea=[];
    for (const tarea of arrayTareas) {
        if((tarea.prioridad==selPrioridad || selPrioridad=="")){
            arrayFiltradoTarea.push(tarea)
        } 
    }
    pintarTareas(arrayFiltradoTarea)
}

function actualizarContador(arrayTareas) {
    let pendientes = 0;
    for (const tarea of arrayTareas) {
        if (!tarea.completada) {
            pendientes++;
        }
    }

    const contador = document.getElementById("contador");
    if (pendientes == 0) {
        contador.innerHTML = "¡No tienes tareas pendientes!";
    } else {
        contador.innerHTML = "Tienes " + pendientes + " tareas pendientes de " + arrayTareas.length;
    }
}
function quitarResalto(){
    const navs =document.querySelectorAll(".nav-link");
    for (const nav of navs) {
        nav.classList.remove("text-warning")
        nav.classList.add("text-white")
    }
}

function resaltar(id){
    quitarResalto();
    const nav =document.getElementById(id);
        nav.classList.remove("text-white")
        nav.classList.add("text-warning")
}

function mostrarInicio(){
    ocultar();
    document.getElementById("portada").style.display="block";
    resaltar("navInicio");
}
function mostrarNuevaTarea(){
    ocultar();
    document.getElementById("formTarea").style.display="block";
    resaltar("navNueva");
}
function mostrarMisTareas(){
    ocultar();
    document.getElementById("capaTareas").style.display="block";
    resaltar("navTareas");
    cargarTareas();
}


function validarGuardar(){
    const titulo=document.getElementById("titulo").value.trim();
    const prioAlta=document.getElementById("prioAlta");
    const prioMedia=document.getElementById("prioMedia");
    const prioBaja=document.getElementById("prioBaja");
    const fechaLimite=document.getElementById("fechaLimite").value;

    if(titulo.length<3){
        alert("La tarea debe tener al menos 3 caracteres")
        return false;
    }
    if(prioAlta.checked==false && prioMedia.checked==false && prioBaja.checked==false){
        alert("Debe elegir al menos una prioridad")
        return false;
    }
    if(fechaLimite==""){
        alert("Debe elegir una fecha")
        return false;
    }
    return true;

}

function guardarTarea(){
    if(validarGuardar()==false){
        return;
    }

    const nuevaTarea = {
        titulo: document.getElementById("titulo").value.trim(),
        prioridad: document.querySelector("input[name=prioridad]:checked").value,
        fechaLimite: document.getElementById("fechaLimite").value
    };
    fetch("http://localhost:9999/crearTarea", {
        method: "POST",
        body: JSON.stringify(nuevaTarea),
        headers: { "Content-Type": "application/json" }
    })
    .then(respuesta => respuesta.text())
    .then(respuesta => {
        if (respuesta === "Ok") {
           alert("Tarea guardada");
           document.getElementById("formTarea").reset();
           mostrarMisTareas();

        } else {
            alert("No se ha podido registrar la tarea");
        }
    })
    .catch(error => {
        console.log(error);
        alert("No se ha podido conectar con el servidor");
    });
}

// "2026-11-20" → "20/11/2026"
function formatearFecha(fecha) {
    const partes = fecha.split("-");
    return partes[2] + "/" + partes[1] + "/" + partes[0];
}
function pintarTareas(tareas){
    const contenedor = document.getElementById("tablaTareas");
        contenedor.innerHTML = "";

        if (tareas.length == 0) {
            contenedor.innerHTML = "<p>No hay tareas registradas</p>";
            return;
        }

        const tabla = document.createElement("table");
        tabla.className = "table table-striped align-middle";
        const thead = document.createElement("thead");
        thead.className = "table-dark";
        thead.innerHTML = "<tr><th>Tarea</th><th>Prioridad</th><th>Fecha Limite</th><th>Acciones</th></tr>";
        const tbody = document.createElement("tbody");

        for (const tarea of tareas) {
            const fila = document.createElement("tr");

            const tdTarea = document.createElement("td");
            tdTarea.innerHTML = tarea.titulo;

            const tdPrioridad = document.createElement("td");
            const estado = document.createElement("span");
            estado.innerHTML=tarea.prioridad

            if(tarea.prioridad == "Alta"){
                estado.className = "badge bg-danger";
               

            
            } else if(tarea.prioridad == "Media"){
                estado.className = "badge bg-warning";

            
            } else if(tarea.prioridad == "Baja"){
                estado.className = "badge bg-success";
                
            }
            tdPrioridad.appendChild(estado)
            const tdFechaLimite = document.createElement("td");
            tdFechaLimite.innerHTML = formatearFecha(tarea.fechaLimite);

            if(tarea.completada){
                fila.classList.add("table-secondary")
                tdTarea.classList.add("text-decoration-line-through")
            }
            const tdAccion = document.createElement("td");
           
            const botonCompletar = document.createElement("button");
            botonCompletar.type = "button";
            const botonEliminar = document.createElement("button");
            botonEliminar.type = "button";
            if(!tarea.completada){
                botonCompletar.className = "btn btn-success";
                botonCompletar.textContent = "Completar";
                botonCompletar.dataset.id= tarea.idTarea;
                botonCompletar.dataset.nombreTarea=tarea.titulo;
                botonCompletar.dataset.accion="completar";
                
                tdAccion.appendChild(botonCompletar)
                
            }
            botonEliminar.className = "btn btn-danger";
            botonEliminar.textContent = "Eliminar";
            botonEliminar.dataset.id = tarea.idTarea; 
            botonEliminar.dataset.nombreTarea=tarea.titulo;
            botonEliminar.dataset.accion="eliminar";
            tdAccion.appendChild(botonEliminar)
                    
            fila.append(tdTarea, tdPrioridad, tdFechaLimite, tdAccion);
            tbody.appendChild(fila);
        }

        tabla.append(thead, tbody);
        contenedor.appendChild(tabla);
    }

function cargarTareas(){
fetch("http://localhost:9999/buscarTareas", {
        method: "GET",
        headers: { "Content-Type": "application/json" }
    })
    .then(respuesta => {
        if (respuesta.ok) {
            return respuesta.json();
        }
        throw new Error(respuesta.status);
    })
    
        .then(tareas => {
            guardarTareas(tareas)
            pintarTareas(tareas);
            actualizarContador(tareas)
        })
        .catch(error => {
            console.log(error);
            alert("No se han podido cargar las tareas");
    })
}

function guardarTareas(datos) {
    arrayTareas = [];      // vaciar antes, para que no se dupliquen
    for (const tarea of datos) {
        arrayTareas.push(tarea);
    }
}

function eliminarTarea(id, tareaNombre){
    const tareaId = id;

    const nombreTarea=tareaNombre;

if(confirm("Seguro que quieres borrar la tarea: " + nombreTarea + "?")){
      fetch("http://localhost:9999/eliminarTarea?idTarea=" + tareaId, {   // sin espacio después del =
        method: "DELETE",
          headers: {
            "Content-Type": "application/json"
          }
      })
      .then(respuesta => respuesta.text()) //formato del devolucion del servidor
      .then(respuesta => {
        if (respuesta === "Ok") {
          alert("Se ha eliminado correctamente");
          cargarTareas();
        } else {
          alert("No se ha podido eliminar la tarea");
        }
      })
      .catch((error) => {
        console.log(error);
        alert("conectar con el servidor para eliminar");
      });
  } else {
    alert("No se ha borrado");
  }
}



function completarTarea(id){
        const tareaId = id;

    fetch("http://localhost:9999/completarTarea?idTarea="+ tareaId, {
        method: "PUT",
    })
    .then(respuesta => respuesta.text())
    .then(respuesta => {
        if (respuesta === "Ok") {
            alert("Tarea actualizada");
            mostrarMisTareas();
        } else {
            alert("No se ha podido actualizar la tarea");
        }
    })
    .catch(error => {
        console.log(error);
        alert("No se ha podido conectar con el servidor");
    });
}





function accionTarea(event){

    if(event.target.tagName!="BUTTON") return 
        const id= event.target.dataset.id;
        const tareaNombre=event.target.dataset.nombreTarea
        const accion=event.target.dataset.accion;

        if(accion=="completar") {
            completarTarea(id, tareaNombre);
        } else if (accion=="eliminar"){
            eliminarTarea(id, tareaNombre);
        }
    
}