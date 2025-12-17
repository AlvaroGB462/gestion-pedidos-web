package com.empresa.web.servicio;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.empresa.web.modelo.Pedido;

@Service
public class PedidoWebServicioImpl implements PedidoWebServicio {

    @Autowired
    private RestTemplate restTemplate; // Para consumir la API REST

    @Value("${api.url}")
    private String apiUrl; // URL base de la API de pedidos

    @Override
    public String crearPedido(Pedido pedido) {
        // Establece el estado inicial del pedido antes de enviarlo
        pedido.setEstado("CREADO");
        restTemplate.postForObject(apiUrl, pedido, Pedido.class);
        return "Pedido creado";
    }

    @Override
    public String cambiarEstadoPedido(Long id, String nuevoEstado) {
        // Obtiene el pedido desde la API
        Pedido pedido = restTemplate.getForObject(apiUrl + "/" + id, Pedido.class);

        if (pedido == null) {
            throw new IllegalArgumentException("Pedido no encontrado");
        }

        String estadoActual = pedido.getEstado();

        // Validar que no sea un estado final
        if (esEstadoFinal(estadoActual)) {
            throw new IllegalStateException("No se puede modificar un pedido finalizado");
        }

        // Validar transición de estado
        if (!esTransicionValida(estadoActual, nuevoEstado)) {
            throw new IllegalStateException(
                    "Transición no permitida: " + estadoActual + " → " + nuevoEstado
            );
        }

        // Llama al endpoint PATCH para actualizar el estado en la API
        restTemplate.patchForObject(
                apiUrl + "/" + id + "/estado?estado=" + nuevoEstado,
                null,
                Void.class
        );

        return "Estado actualizado";
    }

    @Override
    public List<Pedido> listarPedidos() {
        // Obtiene todos los pedidos desde la API
        Pedido[] pedidos = restTemplate.getForObject(apiUrl, Pedido[].class);
        return Arrays.asList(pedidos);
    }

    // Comprueba si un estado es final
    private boolean esEstadoFinal(String estado) {
        return estado.equals("ENTREGADO")
            || estado.equals("CANCELADO")
            || estado.equals("DEVUELTO");
    }

    // Comprueba si la transición entre estados es válida
    private boolean esTransicionValida(String actual, String nuevo) {
        return switch (actual) {
            case "CREADO" -> nuevo.equals("CONFIRMADO") || nuevo.equals("CANCELADO");
            case "CONFIRMADO" -> nuevo.equals("ENVIADO");
            case "ENVIADO" -> nuevo.equals("ENTREGADO") || nuevo.equals("DEVUELTO");
            default -> false;
        };
    }
}
