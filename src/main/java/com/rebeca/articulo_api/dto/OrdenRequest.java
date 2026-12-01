package com.rebeca.articulo_api.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

public record OrdenRequest(
    @NotEmpty(message = "La orden debe tener al menos un detalle") List<@Valid DetalleOrdenRequest> detalles,
    LocalDate fecha
) {}
