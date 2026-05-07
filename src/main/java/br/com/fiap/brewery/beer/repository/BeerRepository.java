package br.com.fiap.brewery.beer.repository;

import br.com.fiap.brewery.beer.model.Beer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BeerRepository extends JpaRepository<Beer, Long> {

    Optional<Beer> findByBreweryId(Long id);
}
