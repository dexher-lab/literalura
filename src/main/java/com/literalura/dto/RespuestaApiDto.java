package com.literalura.dto;

import java.util.List;

/**
 * Record que mapea la respuesta raíz de Gutendex.
 * Ejemplo: { "count": 1, "results": [ {...}, {...} ] }
 */
public record RespuestaApiDto(
        Integer count,
        List<LibroApiDto> results
) {}