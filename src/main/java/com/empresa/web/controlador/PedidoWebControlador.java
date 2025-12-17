package com.empresa.web.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.empresa.web.modelo.Pedido;
import com.empresa.web.servicio.PedidoWebServicio;

@Controller
@RequestMapping("/web/pedidos")
public class PedidoWebControlador {

    private final PedidoWebServicio servicio;

    public PedidoWebControlador(PedidoWebServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public String listarPedidos(Model model) {
        // Agrega la lista de pedidos al modelo para mostrar en la vista
        model.addAttribute("pedidos", servicio.listarPedidos());
        return "index"; // devuelve la plantilla index.html
    }

    @PostMapping
    public String crear(@ModelAttribute Pedido pedido) {
        // Envía el pedido al servicio que llama al API
        servicio.crearPedido(pedido);
        return "redirect:/web/pedidos"; // redirige a la lista de pedidos
    }

    @PostMapping("/{id}/estado")
    public String cambiarEstado(@PathVariable Long id,
                                @RequestParam String estado) {
        // Cambia el estado de un pedido usando el servicio web
        servicio.cambiarEstadoPedido(id, estado);
        return "redirect:/web/pedidos"; // redirige a la lista de pedidos
    }
}
