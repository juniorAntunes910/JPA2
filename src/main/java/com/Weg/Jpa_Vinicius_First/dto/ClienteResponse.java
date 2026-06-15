package com.Weg.Jpa_Vinicius_First.dto;

import java.util.List;

public record ClienteResponse(
    Long id,
    String nome,
    List<Long> pedidos
) {

}
