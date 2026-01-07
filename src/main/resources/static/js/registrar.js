$(document).ready(function() {



});

async function registrarUsuario(event) {
    event.preventDefault();

    let datos = {}
    datos.nombre = document.getElementById('txtNombre').value;
    datos.correo = document.getElementById('txtEmail').value;
    datos.password = document.getElementById('txtPassword').value;
    let repetirPassword = document.getElementById('txtRepeatPassword').value;

    let correo = datos.correo == null ? "-" : datos.correo;

    if (repetirPassword !== datos.password){
        alert("La verificación de contraseña no coincide");
        return;
    }


    const respuesta = await fetch('/biblioteca/usuarios', {

        method: 'POST',
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(datos)
    });

    const usuarios = await respuesta.json();

}
