package com.rebeca.articulo_api.service.implementations;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.rebeca.articulo_api.model.Articulo;
import com.rebeca.articulo_api.model.Categoria;
import com.rebeca.articulo_api.repository.ArticuloRepository;
import com.rebeca.articulo_api.repository.CategoriaRepository;
import com.rebeca.articulo_api.service.ArticuloService;
import com.rebeca.articulo_api.utils.exceptions.ArticuloNoEncontradoException;
import com.rebeca.articulo_api.utils.exceptions.StockInsuficienteException;


@Service
public class ArticuloServiceImpl implements ArticuloService {

    private final ArticuloRepository articuloRepository;
    private final CategoriaRepository categoriaRepository;

    @Autowired
    public ArticuloServiceImpl(ArticuloRepository articuloRepository, CategoriaRepository categoriaRepository) {
        this.articuloRepository = articuloRepository;
        this.categoriaRepository = categoriaRepository;
    }
    
    @Override
    public Articulo guardarArticulo(Articulo articulo) {
        Articulo nuevo = new Articulo(
            articulo.getId(),
            articulo.getNombre(),
            articulo.getPrecio(),
            resolverCategoria(articulo),
            articulo.getCantidadStock()
        );
        return articuloRepository.save(nuevo);
    }

    @Override
    public Articulo obtenerArticuloPorId(Long id) {
        return articuloRepository.findById(id)
            .orElseThrow(() -> new ArticuloNoEncontradoException(id));
    }

    @Override
    public List<Articulo> obtenerTodosLosArticulos() {
        return articuloRepository.findAll();
    }

    @Override
    public List<Articulo> obtenerArticulosOrdenadosPorPrecio(boolean ascendente) {
        Sort sort = ascendente ? Sort.by("precio").ascending() : Sort.by("precio").descending();
        return articuloRepository.findAll(sort);
    }

    @Override
    public List<Articulo> buscarPorRangoPrecios(Double min, Double max) {
        if (min != null && max != null && min > max) {
            throw new IllegalArgumentException("El precio mínimo no puede ser mayor que el precio máximo.");
        }
        return articuloRepository.findByPrecioRange(min, max);
    }

    @Override
    public Articulo actualizarArticulo(Long id, Articulo articulo) {
        obtenerArticuloPorId(id);
        Articulo actualizado = new Articulo(
            id,
            articulo.getNombre(),
            articulo.getPrecio(),
            resolverCategoria(articulo),
            articulo.getCantidadStock()
        );
        return articuloRepository.save(actualizado);
    }

    @Override
    public boolean eliminarArticulo(Long id) {
        if(!articuloRepository.existsById(id)){
            throw new ArticuloNoEncontradoException(id);
        }
        articuloRepository.deleteById(id);
        return true;
    }

    @Override
    public Optional<Articulo> obtenerArticuloPorNombre(String nombre) {
        return articuloRepository.findFirstByNombreContainingIgnoreCase(nombre);
    }

    @Override
    public List<Articulo> obtenerArticulosPorCategoria(Categoria categoria) {
        return articuloRepository.findAllByCategoria(categoria);
    }

    @Override
    public List<Articulo> obtenerArticulosPorCategoriaId(Long categoriaId) {
        return articuloRepository.findAllByCategoria_Id(categoriaId);
    }
    


    @Override
    public boolean cambiarPrecio(Long id, Double nuevoPrecio) {
        Articulo articulo = obtenerArticuloPorId(id);
        articulo.cambiarPrecio(nuevoPrecio);
        articuloRepository.save(articulo);
        return true;
    }

    @Override
    public boolean ingresarStock(Long id, int cantidad) {
        Articulo articulo = obtenerArticuloPorId(id);
        articulo.ingresarStock(cantidad);
        articuloRepository.save(articulo);
        return true;
    }

    @Override
    public boolean restarStock(Long id, int cantidad) throws StockInsuficienteException{
        Articulo articulo = obtenerArticuloPorId(id);
        articulo.restarStock(cantidad);
        articuloRepository.save(articulo);
        return true;
    }

    private Categoria resolverCategoria(Articulo articulo) {
        Categoria categoria = articulo.getCategoria();
        if (categoria == null || categoria.getId() == null) {
            throw new IllegalArgumentException("La categoría es obligatoria.");
        }
        return categoriaRepository.findById(categoria.getId())
            .orElseThrow(() -> new IllegalArgumentException("La categoría seleccionada no existe."));
    }
    
}
