package com.rebeca.articulo_api.dto;

import jakarta.validation.constraints.PositiveOrZero;

public record CantidadRequest(
    @PositiveOrZero(message = "La cantidad debe ser un valor positivo o cero") int cantidad
) {}
