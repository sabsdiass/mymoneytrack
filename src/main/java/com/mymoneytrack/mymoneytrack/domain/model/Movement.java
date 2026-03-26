package com.mymoneytrack.mymoneytrack.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "movements")
@Data // Cria Getters, Setters, equals, hashCode e toString automaticamente!
@NoArgsConstructor // Cria o construtor vazio (que o Hibernate exige)
@AllArgsConstructor // Cria o construtor com todos os campos (útil para nós)
public class Movement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private Double amount;
    private String category;
    private LocalDate date;
}