package com.Weg.Jpa_Vinicius_First.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.Weg.Jpa_Vinicius_First.dto.ClienteRequest;
import com.Weg.Jpa_Vinicius_First.dto.ClienteResponse;
import com.Weg.Jpa_Vinicius_First.model.Cliente;
import com.Weg.Jpa_Vinicius_First.model.Pedido;

@Component
public class ClienteMapper {

    public Cliente toEntitty(ClienteRequest clienteRequest) {
        return new Cliente(
                clienteRequest.nome(),
                clienteRequest.pedidos());
    }

    public ClienteResponse toResponse(Cliente cliente){
        List<Long> pedidosIds = cliente.getPedidos()
                                        .stream()
                                        .map(Pedido::getId)
                                        .toList();

        return new ClienteResponse(
            cliente.getId(), 
            cliente.getNome(),
            pedidosIds
        );
    }

}
