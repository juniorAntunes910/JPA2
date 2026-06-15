package com.Weg.Jpa_Vinicius_First.mapper;

import org.springframework.stereotype.Component;

import com.Weg.Jpa_Vinicius_First.dto.PedidoRequest;
import com.Weg.Jpa_Vinicius_First.dto.PedidoResponse;
import com.Weg.Jpa_Vinicius_First.model.Cliente;
import com.Weg.Jpa_Vinicius_First.model.Pedido;

@Component
public class PedidoMapper {
    private final ClienteMapper clienteMapper;

    

    public PedidoMapper(ClienteMapper clienteMapper) {
        this.clienteMapper = clienteMapper;
    }

    public Pedido toEntitty(PedidoRequest pedidoRequest, Cliente cliente) {
        return new Pedido(
                pedidoRequest.preco(),
                cliente);
    }

    public PedidoResponse toResponse(Pedido pedido) {
        return new PedidoResponse(
                pedido.getId(),
                pedido.getPreco(),
                clienteMapper.toResponse(pedido.getCliente()));
    }
}
