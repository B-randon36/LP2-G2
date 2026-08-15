package pe.edu.upeu.bomerp.catalogo.producto.dto;

import java.math.BigDecimal;

/**
 * Producto Request DTO.
 * Documentado para S1, el registro se implementará en S2.
 */
public record ProductoRequest(String nombre, BigDecimal precio, Integer stock) {
}
