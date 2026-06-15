package com.Weg.Jpa_Vinicius_First.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Weg.Jpa_Vinicius_First.dto.ClienteRequest;
import com.Weg.Jpa_Vinicius_First.dto.ClienteResponse;
import com.Weg.Jpa_Vinicius_First.mapper.ClienteMapper;
import com.Weg.Jpa_Vinicius_First.model.Cliente;
import com.Weg.Jpa_Vinicius_First.repository.ClienteRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteMapper clienteMapper;
    private final ClienteRepository clienteRepository;

    public ClienteResponse create(ClienteRequest clienteRequest) {

        Cliente cliente = clienteMapper.toEntitty(clienteRequest);

        clienteRepository.save(cliente);

        return clienteMapper.toResponse(cliente);
    }

    public List<ClienteResponse> readAll() {
        List<Cliente> lClientes = clienteRepository.findAll();

        return lClientes.stream()
                .map(clienteMapper::toResponse)
                .toList();

    }

    public ClienteResponse readById(Long id){
        Cliente cliente = clienteRepository.findById(id).orElse(null);

        if(cliente == null){
            throw new RuntimeException("Cliente não existe");
        }
        return clienteMapper.toResponse(cliente);
    }

    public ClienteResponse update(Long id, ClienteRequest clienteRequest){
        Cliente cliente = clienteRepository.findById(id).orElse(null);

        if(cliente == null){
            throw new RuntimeException("Cliente não existe");
        }

        cliente.setNome(clienteRequest.nome());
        cliente.setPedidos(clienteRequest.pedidos());
        clienteRepository.save(cliente);
        return clienteMapper.toResponse(cliente);
    }

    public void delete(Long id){
        Cliente cliente = clienteRepository.findById(id).orElse(null);

        if(cliente == null){
            throw new RuntimeException("Cliente não existe");
        }
        clienteRepository.deleteById(id);
    }


    
}
