// Call the dataTables jQuery plugin
$(document).ready(function() {

cargarLibros();

  $('#librosTabla').DataTable();
});

async function cargarLibros() {

    const respuesta = await fetch('/biblioteca/lista', {

        method: 'GET',
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json'
        }
    });

    const libros = await respuesta.json();

    let listadoHTML = '';

    for (let l of libros) {

        let botonEliminar =`
            <a href="#"  onclick="eliminarLibro('${l.id}')" class="btn btn-danger btn-circle btn-sm">
            <i class="fas fa-trash"></i>
        </a>`;


        let fila = `
            <tr>
                <td>${l.id}</td>
                <td>${l.titulo}</td>
                <td>${l.autor}</td>
                <td>${l.anio}</td>
                <td>${l.disponible}</td>
                <td>${botonEliminar}</td>
            </tr>`;



        listadoHTML += fila;
    }
    document.querySelector('#librosTabla tbody').innerHTML = listadoHTML;


}
 async function eliminarLibro(id) {
    if (!confirm("Desea eliminar el siguiente usuario")){
        return;
    }

    const request = await fetch('biblioteca/lista/' + id,{
    method: 'DELETE',
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json'
        }
    });

    location.reload();
}