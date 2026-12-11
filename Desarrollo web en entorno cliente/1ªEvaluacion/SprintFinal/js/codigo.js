document.getElementById("nav-registrar").addEventListener("click", mostrarRegistrar);
document.getElementById("nav-listado").addEventListener("click", mostrarListado);
document.getElementById("nav-media").addEventListener("click", mostrarMedia);
document.getElementById("nav-home").addEventListener("click", mostrarHome);
//document.getElementById("btn-registrar").addEventListener("click", registrarEncuesta)
//document.getElementById("btn-limpiar").addEventListener("click", limpiarRegistrar);
document.getElementById("tabla-listado").addEventListener("click", accionEncuesta);



mostrarInicio();
let arrayEncuestas=[];

function ocultar(){
    document.getElementById("vista-home").style.display="none";
    document.getElementById("formulario-registrar").style.display="none";
    document.getElementById("vista-listado").style.display="none";
    document.getElementById("vista-media").style.display="none";
}
function mostrarHome(){
    ocultar();
    document.getElementById("vista-home").style.display="block";


}


function mostrarRegistrar(){
    ocultar();
    document.getElementById("formulario-registrar").style.display="block";
    cargarFormulario();
}

function cargarFormulario(){
    if (document.getElementById("form-encuesta")) return;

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

        document.getElementById("btn-registrar").addEventListener("click", function(){
            registrarEncuesta();
        });
        document.getElementById("btn-limpiar").addEventListener("click", function(){
            limpiarRegistrar();
        });
    })
    .catch(error => {
        console.log(error);
        alert("No se ha podido cargar el formulario");
    });
}

function mostrarInicio(){
    ocultar();
    document.getElementById("vista-home").style.display="block";
}

function mostrarListado(){
    ocultar();
    document.getElementById("vista-listado").style.display="block";
    cargarEncuestas();
}
function mostrarMedia(){
    ocultar();
    document.getElementById("vista-media").style.display="block";
    calcularMedia();
}


function pintarEncuesta(encuestas){
    const contenedor = document.getElementById("tabla-listado");
        contenedor.innerHTML = "";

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
            botonEliminar.dataset.tareaNombre=encuesta.respuesta;
            botonEliminar.dataset.accion="eliminar";
            tdAccion.appendChild(botonEliminar)
                    
            fila.append(tdRespuesta, tdValoracion, tdAccion);
            tbody.appendChild(fila);
        }

        tabla.append(thead, tbody);
        contenedor.appendChild(tabla);
}


function eliminarEncuesta(id, tareaNombre){
    const encuestaId = id;
    const nombreTarea=tareaNombre;
    console.log(encuestaId, nombreTarea)

if(confirm("Seguro que quieres borrar la encuesta: " + nombreTarea + "?")){
      fetch("http://localhost:9999/eliminarEncuesta?id=" + encuestaId, {   
        method: "DELETE",
          headers: {
            "Content-Type": "application/json"
          }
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
      .catch((error) => {
        console.log(error);
        alert("conectar con el servidor para eliminar");
      });
  } else {
    alert("No se ha borrado");
  }
}


function accionEncuesta(event){

    if(event.target.tagName!="BUTTON") return 
        const id= event.target.dataset.id;
        const tareaNombre=event.target.dataset.tareaNombre
        const accion=event.target.dataset.accion;

    if (accion=="eliminar"){
            eliminarEncuesta(id, tareaNombre);
    }
    
}

function cargarEncuestas(){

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
            guardarEncuestas(encuestas)
            pintarEncuesta(encuestas);
        })
        .catch(error => {
            console.log(error);
            alert("No se han podido cargar las encuestas");
    })
}

function guardarEncuestas(encuestas) {
    arrayEncuestas = [];      
    for (const encuesta of encuestas) {
        arrayEncuestas.push(encuesta);
    }
}

function registrarEncuesta(){
    const nuevaEncuesta = {
        respuesta: document.getElementById("comentario-encuesta").value.trim(),
        valoracion: document.querySelector("input[name=radioEncuesta]:checked").value,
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


function limpiarRegistrar(){
    const formulario=document.getElementById("form-encuesta");
    formulario.reset() ;
    alert("Encuesta limpiada");
}

function calcularMedia(){
    const capaMedia=document.getElementById("media-encuestas");
    capaMedia.innerHTML="";
    const formatoMedia=document.createElement("h1");
    formatoMedia.setAttribute("style", "text-align: center")
    formatoMedia.classList.add("text-primary");
    let totalValoracion=0;
    let contador=0;
    let media=0
    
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
           for (const encuesta of encuestas) {
            totalValoracion+=encuesta.valoracion;
            console.log(encuesta.valoracion)
            contador++;
        }
            if (contador > 0) {
                media=(totalValoracion/contador).toFixed(1);
            } else {
                media=(0).toFixed(1);
            }
            console.log("Media: " +media)
            formatoMedia.innerHTML=media;
            capaMedia.appendChild(formatoMedia);

        })
        .catch(error => {
            console.log(error);
            alert("No se han podido cargar las encuestas");
    })
}

