package com.projeto.paisesSpring.pais;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizarPais(
    @NotNull
    Long id,
    String nome,
	String capital,
	Continente continente,
	Long populacao
) {

}
