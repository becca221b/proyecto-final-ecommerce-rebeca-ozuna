package com.rebeca.articulo_api.dto;

import com.rebeca.articulo_api.model.Categoria;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record ArticuloRequest(
    @NotBlank(message = "El nombre es obligatorio") String nombre,
    @NotNull(message = "El precio es obligatorio") @Positive(message = "El precio debe ser mayor a cero") Double precio,
    @PositiveOrZero(message = "La cantidad en stock debe ser un valor positivo o cero") int cantidadStock,
    @NotNull(message = "La categoría es obligatoria") Categoria categoria
) {}
