package com.empresa.web.servicio;

import com.empresa.web.modelo.Pedido;
import java.util.List;

public interface PedidoWebServicio {

    // Método para crear un nuevo pedido a través de la API
    String crearPedido(Pedido pedido);

    // Método para cambiar el estado de un pedido existente a través de la API
    String cambiarEstadoPedido(Long id, String nuevoEstado);

    // Método para obtener la lista de todos los pedidos desde la API
    List<Pedido> listarPedidos();
}
