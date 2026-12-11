document.getElementById("guardarCredenciales").addEventListener("click", guardarCredenciales);
document.getElementById("limpiarCredenciales").addEventListener("click", limpiarCredenciales);
document.getElementById("btnLoginUsuario").addEventListener("click", iniciarSesion);

inicioAutomatico();  

function inicioAutomatico() {
    const usuario = localStorage.getItem("usuario");
    const contrasena = localStorage.getItem("contrasena");

    if (usuario == "DAW" && contrasena == "1234") {
        ocultar();
        mostrarBienvenida();
    }
}

function mostrarBienvenida() {
    const texto=document.createElement("h1");
    texto.innerHTML="Bienvenido a DAW";
    texto.setAttribute("style", "text-align: center");
    cuerpo.appendChild(texto);
}

function iniciarSesion(){
    if(validarDatos()!=true){
        alert("Usuario y Contraseña incorrectos");
        return;
    }
    ocultar();
    mostrarBienvenida();
}

function ocultar(){
    document.getElementById("formLoginUsuario").style.display="none";
}

function guardarCredenciales(event) {
    event.preventDefault();

    const usuario = document.getElementById("usuarioLogin").value;
    const contrasena = document.getElementById("contrasenaLogin").value;

    localStorage.setItem("usuario", usuario);
    localStorage.setItem("contrasena", contrasena);

    alert("Credenciales guardadas");
}

function validarDatos(){
    const usuario=document.getElementById("usuarioLogin").value;
    const contrasena=document.getElementById("contrasenaLogin").value;

    if(usuario!="DAW" || usuario==""){
        return false
    }
    if(contrasena!="1234" || contrasena==""){
        return false
    }

    return true;
}

function limpiarCredenciales(event){
    event.preventDefault();
    localStorage.removeItem("usuario");
    localStorage.removeItem("contrasena");

    alert("Credenciales borradas");
}