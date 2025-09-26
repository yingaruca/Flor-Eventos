let idEvento = 0;

// Obtener los parámetros de la URL actual
const parametros = new URLSearchParams(window.location.search);

// Obtener el valor del parámetro "idEvento"
if (parametros.has('idEvento')) {
    idEvento = parametros.get('idEvento');
} else {
    alert("No se encontró el ID del evento.");
}
console.log("Cargando evento con idEvento:", idEvento);
// Cargar detalles del evento
function cargarEvento(idEvento) {
    fetch(`http://localhost:9003/evento/uno/${idEvento}`)
        .then(res => {
            if (!res.ok) throw new Error("Error al obtener el evento");
            return res.json();
        })
        .then(evento => {
            document.getElementById("eventoNombre").textContent = evento.nombre || 'Sin nombre';
            document.getElementById("eventoDescripcion").textContent = evento.descripcion || 'Sin descripción';
            document.getElementById("eventoFechaInicio").textContent = evento.fechaInicio || 'Sin fecha';
            document.getElementById("eventoUnidadDuracion").textContent = evento.unidadDuracion || 'meses';
            document.getElementById("eventoDuracion").textContent = evento.duracion || '0';
            document.getElementById("eventoDireccion").textContent = evento.direccion || 'No especificada';
            document.getElementById("eventoAforo").textContent = evento.aforoMaximo || 'No definido';
            document.getElementById("eventoPrecio").textContent = evento.precio?.toFixed(2) || '0.00';
            document.getElementById("eventoTipo").textContent = evento.tipo?.nombre || 'Sin tipo';

            // Imagen principal si está presente
            const img = document.getElementById("imgPrincipalEvento");
            if (img && evento.imagenPrincipal) {
                img.src = evento.imagenPrincipal;
            }
        })
        .catch(err => {
            console.error("Error al cargar el evento:", err);
            alert("No se pudo cargar la información del evento.");
        });
}

// Llamar a la función al cargar la página
document.addEventListener('DOMContentLoaded', () => {
    cargarEvento(idEvento);
});

// 为“Reservar Ahora”按钮添加点击事件，打开弹窗
document.getElementById("btnReservar").addEventListener("click", function() {
    abrirModalReserva(1); // 假设事件ID为1，实际使用时可以根据需要动态传递
});


// 打开预定弹窗，显示事件详情
async function abrirModalReserva(idEvento) {
    const res = await fetch(`http://localhost:9003/evento/uno/${idEvento}`);
    if (res.ok) {
        const evento = await res.json();

        // 显示事件详细信息（不可编辑）
        const contenido = document.getElementById("contenido-reserva");
        contenido.innerHTML = `
            <strong>Nombre del Evento:</strong> ${evento.nombre}<br>
            <strong>Precio:</strong> ${evento.precio.toFixed(2)}<br>
            <strong>Situación:</strong> ${evento.estado}<br>
            <strong>Descripción:</strong> ${evento.descripcion}<br>
        `;


    }

        // 显示弹窗
        const modal = document.getElementById("modal-reserva");
        modal.style.display = "flex";
    }


// 关闭预定弹窗
function cerrarModalReserva() {
    document.getElementById("modal-reserva").style.display = "none";
}

// 保存用户的预定，更新票数
async function guardarReserva() {
    const cantidad = document.getElementById("cantidad").value;
    const reserva = {

        idEvento: idEvento,
        idUsuario: idUsuario,
        cantidad: cantidad
    };

    // 发送PUT请求到后台，更新预定
    const res = await fetch("http://localhost:9003/reserva/modificar", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(reserva)
    });

    if (res.ok) {
        alert("Reserva actualizada con éxito");
        cerrarModalReserva();
    } else {
        alert("Error al actualizar la reserva");
    }
}