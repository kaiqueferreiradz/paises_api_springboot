package com.projeto.paisesSpring.pais;

public record DadosDetalhes(
    Long id,
    String nome,
	String capital,
	Continente continente,
	Long populacao,
    Boolean Ativo
) {
    public DadosDetalhes(Pais pais)
    {
        this(pais.getId(), pais.getNome(), pais.getCapital(), pais.getContinente(), pais.getPopulacao(),pais.getAtivo());
    }
}
