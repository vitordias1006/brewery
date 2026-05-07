package br.com.fiap.brewery.brewery.service;

import br.com.fiap.brewery.brewery.dto.BreweryRequest;
import br.com.fiap.brewery.brewery.dto.BreweryResponse;
import br.com.fiap.brewery.brewery.model.Brewery;
import br.com.fiap.brewery.brewery.repository.BreweryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class BreweryService {

    private final BreweryRepository breweryRepository;

    public Page<BreweryResponse> findAll(Pageable pageable){
        Page<Brewery> breweries = breweryRepository.findAll(pageable);
        return breweries.map(BreweryResponse::fromEntity);
    }

    public BreweryResponse findById(Long id){
        Brewery brewery = breweryRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );

        return BreweryResponse.fromEntity(brewery);
    }

    public BreweryResponse create(BreweryRequest breweryRequest){
        Brewery brewery = breweryRequest.toEntity();
        Brewery response = breweryRepository.save(brewery);
        return BreweryResponse.fromEntity(response);
    }

    public BreweryResponse update(Long id, BreweryRequest breweryRequest){
        Brewery brewery = breweryRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );

        brewery.setName(breweryRequest.name());
        brewery.setCountry(breweryRequest.country());

        Brewery response = breweryRepository.save(brewery);
        return BreweryResponse.fromEntity(response);
    }

    public void delete(Long id){
        breweryRepository.deleteById(id);
    }
}
