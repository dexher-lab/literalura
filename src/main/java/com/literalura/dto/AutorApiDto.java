package com.literalura.dto;

import com.google.gson.annotations.SerializedName;

/**
 * Record que mapea un autor tal como viene en la respuesta JSON de Gutendex.
 * Ejemplo de JSON: { "name": "Twain, Mark", "birth_year": 1835, "death_year": 1910 }
 */
public record AutorApiDto(
        String name,

        @SerializedName("birth_year")
        Integer birthYear,

        @SerializedName("death_year")
        Integer deathYear
) {}