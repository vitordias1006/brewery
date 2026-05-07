package br.com.fiap.brewery.beer.model;

import br.com.fiap.brewery.brewery.model.Brewery;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "beers")
@Builder
public class Beer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private Double alcoholContent;

    private String harmonization;

    @ManyToOne
    private Brewery brewery;
}
