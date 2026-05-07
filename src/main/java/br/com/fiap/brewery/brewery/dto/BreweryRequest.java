package br.com.fiap.brewery.brewery.dto;

import br.com.fiap.brewery.brewery.model.Brewery;
import jakarta.validation.constraints.NotBlank;

public record BreweryRequest(
        @NotBlank
        String name,
        @NotBlank
        String country
) {

    public Brewery toEntity(){
        return Brewery.builder()
                .name(name)
                .country(country)
                .build();
    }
}
