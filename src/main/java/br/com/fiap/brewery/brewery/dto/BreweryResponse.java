package br.com.fiap.brewery.brewery.dto;

import br.com.fiap.brewery.brewery.model.Brewery;

public record BreweryResponse(
        Long id,
        String name,
        String country
) {

    public static BreweryResponse fromEntity(Brewery brewery){
        return new BreweryResponse(
                brewery.getId(),
                brewery.getName(),
                brewery.getCountry()
        );
    }
}
