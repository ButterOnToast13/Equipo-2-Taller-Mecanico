// Datos en memoria
let clientes = [];
let nextClienteId = 1;

// Funciones generales
function showForm(formId) {
    document.getElementById(formId).style.display = 'block';
}

function hideForm(formId) {
    document.getElementById(formId).style.display = 'none';
}

// Clientes
function addCliente(event) {
    event.preventDefault();
    const nombre = document.getElementById('clienteNombre').value;
    const telefono = document.getElementById('clienteTelefono').value;
    const correo = document.getElementById('clienteCorreo').value;
    const direccion = document.getElementById('clienteDireccion').value;

    const cliente = {
        id: nextClienteId++,
        nombre,
        telefono,
        correo,
        direccion
    };

    clientes.push(cliente);
    updateClienteTable();
    hideForm('clienteForm');
    event.target.reset();
}

function updateClienteTable() {
    const tbody = document.getElementById('clienteTableBody');
    tbody.innerHTML = '';
    clientes.forEach(cliente => {
        const row = `<tr>
            <td>${cliente.id}</td>
            <td>${cliente.nombre}</td>
            <td>${cliente.telefono}</td>
            <td>${cliente.correo}</td>
            <td>${cliente.direccion}</td>
            <td>
                <button onclick="editCliente(${cliente.id})">Editar</button>
                <button onclick="deleteCliente(${cliente.id})">Eliminar</button>
            </td>
        </tr>`;
        tbody.innerHTML += row;
    });
}

function editCliente(id) {
    const cliente = clientes.find(c => c.id === id);
    if (cliente) {
        document.getElementById('clienteNombre').value = cliente.nombre;
        document.getElementById('clienteTelefono').value = cliente.telefono;
        document.getElementById('clienteCorreo').value = cliente.correo;
        document.getElementById('clienteDireccion').value = cliente.direccion;
        showForm('clienteForm');
        // Para editar, cambiar el submit
        document.querySelector('#clienteForm form').onsubmit = (event) => updateCliente(event, id);
    }
}

function updateCliente(event, id) {
    event.preventDefault();
    const cliente = clientes.find(c => c.id === id);
    if (cliente) {
        cliente.nombre = document.getElementById('clienteNombre').value;
        cliente.telefono = document.getElementById('clienteTelefono').value;
        cliente.correo = document.getElementById('clienteCorreo').value;
        cliente.direccion = document.getElementById('clienteDireccion').value;
        updateClienteTable();
        hideForm('clienteForm');
        event.target.reset();
        document.querySelector('#clienteForm form').onsubmit = addCliente;
    }
}

function deleteCliente(id) {
    clientes = clientes.filter(c => c.id !== id);
    updateClienteTable();
}

// Cargar datos iniciales si hay
window.onload = () => {
    updateClienteTable();
};