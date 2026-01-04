package com.projeto.paisesSpring.pais;

import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;

public record DadosPais(

    @NotBlank String nome,
	@NotBlank String capital,
	@Enumerated Continente continente,
	Long populacao

) {}
