// Práctica Inmobiliaria DAW
// Nombre:
// Hora de inicio: 12:30
// Hora de fin:

document.getElementById("btnGuardar").type = "button";
document.getElementById("navInicio").addEventListener("click", mostrarPortada);
document.getElementById("navAlta").addEventListener("click", mostrarRegistro);
document.getElementById("navListado").addEventListener("click", mostrarListado);
document.getElementById("navResumen").addEventListener("click", mostrarResumen);
document.getElementById("btnGuardar").addEventListener("click", registrarVivienda);
document.getElementById("filtroTipo").addEventListener("change", filtrarListado);
document.getElementById("buscador").addEventListener("keyup", filtrarListado);
document.getElementById("tabla").addEventListener("click",mostrarDetalle)


mostrarPortada();   // al abrir: solo la portada e "Inicio" resaltado

function ocultar() {
    document.getElementById("portada").style.display = "none";
    document.getElementById("formAlta").style.display = "none";
    document.getElementById("capaListado").style.display = "none";
    document.getElementById("detalle").style.display = "none";
    document.getElementById("capaResumen").style.display = "none";
}

function mostrarDetalle(event){
    const detalle=document.getElementById("detalle");
    if(event.target.tagName=="TD") {
        detalle.innerHTML="";
       const viviendaId=event.target.parentElement.dataset.id;
        const vivienda=arrayViviendas.find(v=> v.id==viviendaId);
        
           
                detalle.style.display = "block";
                const direccion=document.createElement("h5");
                direccion.innerHTML=vivienda.tipo + " en " + vivienda.direccion
                const cp=document.createElement("p");
                cp.innerHTML="Codigo postal: "+vivienda.cp
                const precio=document.createElement("p");
                precio.innerHTML="Precio: "+vivienda.precio.toFixed(2)+ "€"
                detalle.append(direccion, cp, precio)
            }
}

let arrayViviendas=[];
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

function mostrarRegistro() {
    ocultar();
    document.getElementById("formAlta").style.display = "block";
    resaltar("navAlta");
}


function mostrarListado() {
    ocultar();
    document.getElementById("capaListado").style.display = "block";
    resaltar("navListado");
    const contenedor= document.getElementById("tabla")
    contenedor.innerHTML="";
    arrayViviendas=[];
    fetch("http://localhost:9999/buscarViviendas", {
        method: "GET",
        headers: {
        "Content-Type": "application/json",
        }
    })
    .then(respuesta => {
        if (respuesta.ok) {
        return respuesta.json();
        }
        throw new Error(respuesta.status);
    })
    .then(datos => {
        if (datos.length>0) {
            for (const vivienda of datos) {
                arrayViviendas.push(vivienda);
            }
            pintarTabla(arrayViviendas)
        } 

    })
    .catch((error) => {
        console.log("Error" + error + " No hay viviendas para mostrar");
        alert("consultar");
    });
}


function pintarTabla(arrayViviendas){

    const contenedor= document.getElementById("tabla")
    contenedor.innerHTML="";
    const tabla=document.createElement("table");
    tabla.className="table table-striped";
    const tbody=document.createElement("tbody");
    const thead=document.createElement("thead");
    tabla.appendChild(thead);
    tabla.appendChild(tbody);

    const filaCabecera=document.createElement("tr");
    const celdaId=document.createElement("th");
    celdaId.innerHTML="ID"

    const celdaTipo=document.createElement("th")
    celdaTipo.innerHTML="Tipo";

    const celdaDireccion=document.createElement("th");
    celdaDireccion.innerHTML="Direccion";

    const celdaCp=document.createElement("th");
    celdaCp.innerHTML="CP";

    const celdaPrecio=document.createElement("th")
    celdaPrecio.innerHTML="Precio";

    const celdaAcciones=document.createElement("th")
    celdaAcciones.innerHTML="Acciones";

    filaCabecera.append(celdaId, celdaTipo, celdaDireccion, celdaCp, celdaPrecio, celdaAcciones);
    filaCabecera.className = "table-dark";
    thead.appendChild(filaCabecera);


    if(arrayViviendas.length>0) {
      for (const vivienda of arrayViviendas) {

            const fila=document.createElement("tr");
            fila.dataset.id = vivienda.id;    
            const celdaId=document.createElement("td");
            celdaId.innerHTML=vivienda.id;
            fila.appendChild(celdaId);
        
            const celdaTipo=document.createElement("td");
            celdaTipo.innerHTML=vivienda.tipo;
            fila.appendChild(celdaTipo);
    
            const celdaDireccion=document.createElement("td");
            celdaDireccion.innerHTML=vivienda.direccion;
            fila.appendChild(celdaDireccion)
            
            const celdaCp=document.createElement("td");
            celdaCp.innerHTML=vivienda.cp;
            fila.appendChild(celdaCp);
            
            const celdaPrecio=document.createElement("td");
            celdaPrecio.innerHTML=vivienda.precio.toFixed(2)+"€";
            if(vivienda.precio>200000) {
                fila.className="table-warning"
            }
            fila.appendChild(celdaPrecio);
    
            const celdaAccion=document.createElement("td");
            const boton=document.createElement("button");
            boton.type="button";
            boton.textContent="Eliminar";
            boton.dataset.vivienda=vivienda.id;
            boton.dataset.viviendaDireccion=vivienda.direccion
            boton.className = "btn btn-danger";
            boton.addEventListener("click", eliminarVivienda);
            celdaAccion.appendChild(boton);
            fila.appendChild(celdaAccion);
        
    
            tbody.appendChild(fila);
            
        }
        contenedor.appendChild(tabla)
        }else {
            const texto=document.createElement("h2");
            texto.innerHTML="No hay viviendas registradas";
            contenedor.appendChild(texto);
        }
}




function filtrarListado(){
    const selTipo=document.getElementById("filtroTipo").value;
    const buscador=document.getElementById("buscador").value.toLowerCase();
    let arrayFiltrado=[];
    for (const vivienda of arrayViviendas) {
        if((vivienda.tipo==selTipo || selTipo=="") && vivienda.direccion.toLowerCase().includes(buscador)){
            arrayFiltrado.push(vivienda)
        }
    }
    pintarTabla(arrayFiltrado)
}


function mostrarResumen() {
    ocultar();
    document.getElementById("capaResumen").style.display = "block";
    resaltar("navResumen");
    const contenedor = document.getElementById("resumen");
    contenedor.innerHTML = "";

    fetch("http://localhost:9999/buscarViviendas", {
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
        if (datos.length == 0) {
            contenedor.innerHTML = "<p>No hay viviendas registradas</p>";
            return;
        }

        // 1. AGRUPAR por tipo: un objeto { tipo, cantidad, suma } por cada tipo
        const resumen = [];
        let masCara = datos[0];                       // empiezo con la primera
        for (const vivienda of datos) {
            const fila = resumen.find(r => r.tipo == vivienda.tipo);
            if (fila) {
                fila.cantidad++;
                fila.suma += vivienda.precio;
            } else {
                resumen.push({ tipo: vivienda.tipo, cantidad: 1, suma: vivienda.precio });
            }
            // en el mismo bucle: ¿es más cara que la que tenía?
            if (vivienda.precio > masCara.precio) {
                masCara = vivienda;
            }
        }

        // 2. TABLA: cabecera (tu código)
        const tabla = document.createElement("table");
        tabla.className = "table table-striped";
        const thead = document.createElement("thead");
        const tbody = document.createElement("tbody");
        tabla.appendChild(thead);
        tabla.appendChild(tbody);

        const filaCabecera = document.createElement("tr");
        const celdaTipo = document.createElement("th");
        celdaTipo.innerHTML = "Tipo";
        const celdaNumeroViviendas = document.createElement("th");
        celdaNumeroViviendas.innerHTML = "Nº de viviendas";
        const celdaPrecioMedio = document.createElement("th");
        celdaPrecioMedio.innerHTML = "Precio medio";
        filaCabecera.append(celdaTipo, celdaNumeroViviendas, celdaPrecioMedio);
        filaCabecera.className = "table-dark";
        thead.appendChild(filaCabecera);

        // 3. FILAS: una por cada elemento de "resumen"
        for (const r of resumen) {
            const fila = document.createElement("tr");
            const tdTipo = document.createElement("td");
            tdTipo.innerHTML = r.tipo;
            const tdCantidad = document.createElement("td");
            tdCantidad.innerHTML = r.cantidad;
            const tdMedia = document.createElement("td");
            tdMedia.innerHTML = (r.suma / r.cantidad).toFixed(2) + " €";
            fila.append(tdTipo, tdCantidad, tdMedia);
            tbody.appendChild(fila);
        }
        contenedor.appendChild(tabla);

        // 4. VIVIENDA MÁS CARA debajo de la tabla
        const parrafo = document.createElement("p");
        parrafo.innerHTML = "<b>Vivienda más cara:</b> " + masCara.direccion +
                            " — " + masCara.precio.toFixed(2) + " €";
        contenedor.appendChild(parrafo);
    })
    .catch(error => {
        console.log(error);
        alert("No se ha podido cargar el resumen");
    });
}


function validarCp(numero){
    return /^\d{5}$/.test(numero);
}
function validarPrecio(precio){
  return /^\d+(\.\d{1,2})?$/.test(precio);
}
function validarFormulario(){
    const tipo= document.getElementById("tipo").value;
    const direccion=document.getElementById("direccion").value;
    const codigoPostal=document.getElementById("cp").value;
    const precio=document.getElementById("precio").value;

    if(direccion.length<5) {
        alert("La dirección debe tener al menos 5 caracteres")
        console.log(direccion);
        return false;
    }
    
    if(validarCp(codigoPostal)==false){
        alert("El codigo postal debe tener exactamente 5 digitos");
        console.log(codigoPostal);
        return false;
    }
    
    if(validarPrecio(precio)==false || precio<=0){
        alert("El precio es un número mayor que 0 con, como máximo, 2 decimales");
        console.log(precio);
        return false;
    }
    if(tipo=="") {
        alert("Debe seleccionar el tipo de vivienda");
        console.log(tipo);
        return false;
    }
    return true;    
}

function registrarVivienda(){

    if(validarFormulario()!=true){
        return;
    }
    const tipo=document.getElementById("tipo").value;
    const direccion=document.getElementById("direccion").value;
    const cp=document.getElementById("cp").value;
    const precio=document.getElementById("precio").value;

    const vivienda={

        tipo:tipo,
        direccion:direccion,
        cp:cp,
        precio:precio
    }

  const jsonString = JSON.stringify(vivienda)

  fetch('http://localhost:9999/crearVivienda', {
        method: 'POST',
        body: jsonString,
         headers: {
            'Content-Type': 'application/json'
        }
    })
      .then(respuesta => respuesta.text())
      .then(respuesta => {
           if (respuesta === "Ok") {
            alert("Vivienda guardada correctamente.");
            document.getElementById("formAlta").reset();
        }else{
            alert("error al registrar");
        }
      })
      .catch((error) => {
        console.log(error);
        alert("conectar con el servidor para registrar");
      });

}

function eliminarVivienda(event){
    const viviendaId=event.target.dataset.vivienda;
    console.log(viviendaId)
    const vivienda=event.target.dataset.viviendaDireccion
    console.log(vivienda)

     if(confirm("Seguro que quieres eliminar la vivienda de: " + vivienda + "?")){
      fetch("http://localhost:9999/eliminarVivienda?id=" + viviendaId, {   // sin espacio después del =
        method: "DELETE",
          headers: {
            "Content-Type": "application/json"
          }
      })
      .then(respuesta => respuesta.text()) //formato del devolucion del servidor
 
      .then(respuesta => {
        if (respuesta === "Ok") {
          alert("Se ha eliminado correctamente");
          mostrarListado();
        } else {
          alert("Error al eliminar");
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

