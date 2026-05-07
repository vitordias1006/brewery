package br.com.fiap.brewery.beer.controller;

import br.com.fiap.brewery.beer.dto.BeerRequest;
import br.com.fiap.brewery.beer.dto.BeerResponse;
import br.com.fiap.brewery.beer.model.Beer;
import br.com.fiap.brewery.beer.service.BeerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    public ResponseEntity
}
