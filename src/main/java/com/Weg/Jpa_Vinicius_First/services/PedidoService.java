package com.Weg.Jpa_Vinicius_First.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Weg.Jpa_Vinicius_First.dto.PedidoRequest;
import com.Weg.Jpa_Vinicius_First.dto.PedidoResponse;
import com.Weg.Jpa_Vinicius_First.mapper.PedidoMapper;
import com.Weg.Jpa_Vinicius_First.model.Cliente;
import com.Weg.Jpa_Vinicius_First.model.Pedido;
import com.Weg.Jpa_Vinicius_First.repository.ClienteRepository;
import com.Weg.Jpa_Vinicius_First.repository.PedidoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper pedidoMapper;
    private final ClienteRepository clienteRepository;

    public PedidoResponse create(PedidoRequest pedidoRequest){
        Cliente cliente = clienteRepository.findById(pedidoRequest.cliente()).orElse(null);

        if(cliente == null){
            throw new RuntimeException("Cliente não existe");
        }

        Pedido pedido = pedidoMapper.toEntitty(pedidoRequest, cliente);

        pedidoRepository.save(pedido);

        return pedidoMapper.toResponse(pedido);

    }

    public List<PedidoResponse> readAll (){
        List<Pedido> lPedido = pedidoRepository.findAll();

        return lPedido.stream()
                .map(pedidoMapper::toResponse)
                .toList();
    }

    public PedidoResponse readById(Long id){

        Pedido pedido = pedidoRepository.findById(id).orElse(null);
        if(pedido == null){
            throw new RuntimeException("Pedido Não existe");
        }
        return pedidoMapper.toResponse(pedido);
    }

    public PedidoResponse update(Long id, PedidoRequest pedidoRequest){
        Cliente cliente = clienteRepository.findById(id).orElse(null);

        if(cliente == null){
            throw new RuntimeException("Cliente não existe");
        }

        Pedido pedido = pedidoRepository.findById(id).orElse(null);

        if(pedido == null){
            throw new RuntimeException();
        }

        pedido.setPreco(pedidoRequest.preco());
        pedido.setCliente(cliente);
        return pedidoMapper.toResponse(pedido);
    }

    public void delete(Long id){
        Pedido pedido = pedidoRepository.findById(id).orElse(null);

        if(pedido == null){
            throw new RuntimeException("Pedido não existe");
        }
        pedidoRepository.delete(pedido);    
    }

}
