const idEmpleadoBase = "[0-9]{4}(cont|rh|prog|comer)";

const idEmpleadoPattern = "^" + idEmpleadoBase + "$";
const namePattern = "^[a-z A-Z]{4,30}$";
const emailPattern = "^" + idEmpleadoBase + "@almudeyne\\.pl$";
const codPattern = "^[0-9]{4}$";
const codPCPattern = "^[0-9]{5}(win|mac|lin)$";

function checkInput(idInput, pattern) {
    return $(idInput).val().match(pattern) ? true : false;
}

function enableSubmit(idForm) {
    $(idForm + " button.submit").removeAttr("disabled");
}

function disableSubmit(idForm) {
    $(idForm + " button.submit").attr("disabled", "disabled");
}

function checkForm(idForm) {
    $(idForm + " input").on("keyup change", function () {
        if (checkInput("#id-empleado", idEmpleadoPattern) &&
            checkInput("#nombre", namePattern) &&
            checkInput("#apellidos", namePattern) &&
            checkInput("#email", emailPattern) &&
            checkInput("#Cod", codPattern) &&
            checkInput("#Cod_pc", codPCPattern)) {
            enableSubmit(idForm);
        } else {
            disableSubmit(idForm);
        }
    });
}

$(function () {
    checkForm("#contacto");
});


function checkInput(idInput, pattern) {
    var valor = $(idInput).val();
    var ok = valor.match(pattern) ? true : false;

    $(idInput).removeClass("valido invalido");
    if (valor !== "") {
        $(idInput).addClass(ok ? "valido" : "invalido");
    }
    return ok;
}

function checkForm(idForm) {
    $(idForm + " input").on("keyup change", function () {
        var idOk = checkInput("#id-empleado", idEmpleadoPattern);
        var nombreOk = checkInput("#nombre", namePattern);
        var apellidosOk = checkInput("#apellidos", namePattern);
        var emailOk = checkInput("#email", emailPattern);
        var codOk = checkInput("#Cod", codPattern);
        var codPcOk = checkInput("#Cod_pc", codPCPattern);

        if (idOk && nombreOk && apellidosOk && emailOk && codOk && codPcOk) {
            enableSubmit(idForm);
        } else {
            disableSubmit(idForm);
        }
    });
}




