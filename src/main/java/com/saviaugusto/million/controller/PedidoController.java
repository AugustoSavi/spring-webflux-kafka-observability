package com.saviaugusto.million.controller;

import com.saviaugusto.million.service.PedidoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("api")
public class PedidoController {

    private final PedidoService pedidoService;
    private final AtomicLong contador = new AtomicLong(0);

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping("pedidos")
    public String receive() {
        long numero = contador.incrementAndGet();
        String order = "pedido numero: " + numero;
        pedidoService.sendMessageOrder(order);
        return order;
    }
}
