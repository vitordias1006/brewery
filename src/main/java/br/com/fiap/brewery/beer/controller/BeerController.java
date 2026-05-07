package br.com.fiap.brewery.beer.controller;

import br.com.fiap.brewery.beer.dto.BeerRequest;
import br.com.fiap.brewery.beer.dto.BeerResponse;
import br.com.fiap.brewery.beer.service.BeerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/beers")
public class BeerController {

    private final BeerService beerService;

    @PostMapping
    @Operation(
            summary = "Adicionar Nova Cerveja",
            //hidden = true,
            //deprecated = true,
            description = "Adiciona cerveja, insira id de cervejaria para associá-las",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Success"),
                    @ApiResponse(responseCode = "404", description = "Player not found")

            }
    )
    public ResponseEntity<BeerResponse> create(@RequestBody @Valid BeerRequest request){
                BeerResponse response = beerService.create(request);
                return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<BeerResponse>>findAll(Pageable pageable){
        return ResponseEntity.ok(beerService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BeerResponse> findById(@PathVariable Long id){
        return ResponseEntity.ok(beerService.findById(id));
    }

    @GetMapping("/brewery/{id}")
    public ResponseEntity<BeerResponse> findByBreweryId(@PathVariable Long id){
        return ResponseEntity.ok(beerService.findByBrewery(id));
    }

    @PutMapping("/{id}")
    @CacheEvict(value = "brewery", allEntries = true)
    public ResponseEntity<BeerResponse> atualizar(@PathVariable Long id,
                                                  @RequestBody @Valid BeerRequest request){
        BeerResponse response = beerService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        beerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}


