package br.com.fiap.brewery.beer.dto;

import br.com.fiap.brewery.beer.model.Beer;
import br.com.fiap.brewery.brewery.model.Brewery;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BeerRequest(
        @NotBlank
        String name,
        @NotBlank
        String description,
        @NotNull
        Double alcoholContent,
        @NotBlank
        String harmonization,
        Long breweryId
) {
    public Beer toEntity(){
        return Beer.builder()
                .name(name)
                .alcoholContent(alcoholContent)
                .harmonization(harmonization)
                .description(description)
                .build();
    }
}
