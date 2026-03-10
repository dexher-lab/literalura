package com.literalura.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Record que mapea un libro tal como viene en la respuesta JSON de Gutendex.
 * La API devuelve "languages" como lista aunque normalmente tiene un solo elemento.
 */
public record LibroApiDto(
        Integer id,
        String title,
        List<AutorApiDto> authors,
        List<String> languages,

        @SerializedName("download_count")
        Integer downloadCount
) {}