package com.rebeca.articulo_api.dto;

import jakarta.validation.constraints.Positive;

public record ActualizarDetalleOrdenRequest(
    @Positive(message = "La cantidad debe ser mayor a cero") int cantidad
) {}
