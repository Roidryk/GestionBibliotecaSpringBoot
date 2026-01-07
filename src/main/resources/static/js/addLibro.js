$(document).ready(function() {

});

async function addLibro(event) {
    event.preventDefault();

    let datos = {}
    datos.titulo = document.getElementById('txtTitulo').value;
    datos.autor = document.getElementById('txtAutor').value;
    datos.anio = document.getElementById('txtFecha').value;
    datos.disponible = document.getElementById('txtDisponible').value;

    const respuesta = await fetch('/biblioteca/add', {

        method: 'POST',
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(datos)
    });


    if (respuesta.ok) {
        alert("Libro subido correctamente");
    } else {
        alert("Error al subir el libro");
    }

}