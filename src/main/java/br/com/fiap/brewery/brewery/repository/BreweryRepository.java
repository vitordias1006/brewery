package br.com.fiap.brewery.brewery.repository;

import br.com.fiap.brewery.brewery.model.Brewery;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BreweryRepository extends JpaRepository<Brewery, Long> {
}
