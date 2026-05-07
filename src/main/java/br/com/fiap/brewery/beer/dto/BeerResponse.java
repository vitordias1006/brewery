package br.com.fiap.brewery.beer.dto;

import br.com.fiap.brewery.beer.model.Beer;
import br.com.fiap.brewery.brewery.model.Brewery;

public record BeerResponse(
        Long id,
        String name,
        String description,
        Double alcoholContent,
        String harmonization,
        String brewery
) {
    public static BeerResponse fromEntity(Beer beer){
        return new BeerResponse(
                beer.getId(),
                beer.getName(),
                beer.getDescription(),
                beer.getAlcoholContent(),
                beer.getHarmonization(),
                beer.getBrewery().getName()
        );
    }
}
