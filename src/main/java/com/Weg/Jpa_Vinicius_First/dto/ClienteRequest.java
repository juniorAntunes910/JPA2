package com.Weg.Jpa_Vinicius_First.dto;

import java.util.List;

import com.Weg.Jpa_Vinicius_First.model.Pedido;

public record ClienteRequest(
    String nome,
    List<Pedido> pedidos 
) {

}
