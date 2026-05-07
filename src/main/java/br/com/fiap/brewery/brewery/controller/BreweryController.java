package br.com.fiap.brewery.brewery.controller;

import br.com.fiap.brewery.brewery.dto.BreweryRequest;
import br.com.fiap.brewery.brewery.dto.BreweryResponse;
import br.com.fiap.brewery.brewery.service.BreweryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/breweries")
@RequiredArgsConstructor
public class BreweryController {

    private final BreweryService service;

    @PostMapping
    @Operation(
            summary = "Adicionar Nova Cervejaria",
            //hidden = true,
            //deprecated = true,
            description = "Adiciona cervejaria, adicione ela antes de adicionar cervejas",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Success"),
                    @ApiResponse(responseCode = "400", description = "Erro")

            }
    )
    public ResponseEntity<BreweryResponse> create(@RequestBody @Valid BreweryRequest request){
        BreweryResponse response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<BreweryResponse>> findAll(Pageable pageable){
        return ResponseEntity.ok(service.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BreweryResponse> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BreweryResponse> update(@PathVariable Long id,
                                                  @RequestBody @Valid BreweryRequest request){
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
