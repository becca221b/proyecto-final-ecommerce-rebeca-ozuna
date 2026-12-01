package com.rebeca.articulo_api.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rebeca.articulo_api.model.Articulo;
import com.rebeca.articulo_api.model.Categoria;

@Repository 
public interface ArticuloRepository extends JpaRepository<Articulo, Long> {
    Optional<Articulo> findByNombre(String nombre);
    Optional<Articulo> findFirstByNombreContainingIgnoreCase(String nombre);
    List<Articulo> findAllByCategoria(Categoria categoria);
    List<Articulo> findAllByCategoria_Id(Long categoriaId);

    @Query("SELECT a FROM Articulo a WHERE (:min IS NULL OR a.precio >= :min) AND (:max IS NULL OR a.precio <= :max)")
    List<Articulo> findByPrecioRange(@Param("min") Double min, @Param("max") Double max);
}
