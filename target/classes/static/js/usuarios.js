// Call the dataTables jQuery plugin
$(document).ready(function() {
    cargarUsuarios();
  $('#dataTable').DataTable();
});

async function cargarUsuarios(){

    const request = await fetch('usuario/159'){
    method: 'GET'
    headers:
    'Accept': 'application/json',
    'Content-Type': 'application/json'
},
  });
   const usuarios = await request.json();

   consple.log(usuarios);

 }