package br.com.fiap.brewery.beer.service;

import br.com.fiap.brewery.beer.dto.BeerRequest;
import br.com.fiap.brewery.beer.dto.BeerResponse;
import br.com.fiap.brewery.beer.model.Beer;
import br.com.fiap.brewery.beer.repository.BeerRepository;
import br.com.fiap.brewery.brewery.dto.BreweryRequest;
import br.com.fiap.brewery.brewery.dto.BreweryResponse;
import br.com.fiap.brewery.brewery.model.Brewery;
import br.com.fiap.brewery.brewery.repository.BreweryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class BeerService {

    private final BeerRepository repository;

    private final BreweryRepository breweryRepository;


    public Page<BeerResponse> findAll(Pageable pageable){
        Page<Beer> beers = repository.findAll(pageable);
        return beers.map(BeerResponse::fromEntity);
    }

    public BeerResponse findById(Long id){
        Beer beer = repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );

        return BeerResponse.fromEntity(beer);
    }

    public BeerResponse create(BeerRequest beerRequest){
        Brewery brewery = breweryRepository.findById(beerRequest.breweryId()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );

        Beer beer = Beer.builder()
                .name(beerRequest.name())
                .description(beerRequest.description())
                .alcoholContent(beerRequest.alcoholContent())
                .harmonization(beerRequest.harmonization())
                .brewery(brewery)
                .build();
        Beer response = repository.save(beer);
        return BeerResponse.fromEntity(response);
    }

    public BeerResponse update(Long id, BeerRequest beerRequest){
        Brewery brewery = breweryRepository.findById(beerRequest.breweryId()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );
        Beer beer = repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );

        beer.setName(beerRequest.name());
        beer.setAlcoholContent(beerRequest.alcoholContent());
        beer.setDescription(beerRequest.description());
        beer.setHarmonization(beerRequest.harmonization());
        beer.setBrewery(brewery);

        return BeerResponse.fromEntity(repository.save(beer));
    }

    public BeerResponse findByBrewery(Long breweryId){
        Beer beer = repository.findByBreweryId(breweryId).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );

        return BeerResponse.fromEntity(beer);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }
}
