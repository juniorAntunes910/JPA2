package com.Weg.Jpa_Vinicius_First.dto;

public record PedidoResponse(
    Long id,
    double preco, 
    ClienteResponse clienteResponse
) {

}
