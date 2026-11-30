package com.rebeca.articulo_api.dto;

import jakarta.validation.constraints.Positive;

public record DetalleOrdenRequest(
    @Positive(message = "El artículo seleccionado no es válido") Long articuloId,
    @Positive(message = "La cantidad debe ser mayor a cero") int cantidad
) {}
