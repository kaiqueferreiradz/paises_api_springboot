package com.projeto.paisesSpring.pais;



public record DadosListaPais(
    String nome,
	String capital,
	Continente continente,
	Long populacao
) {

    public DadosListaPais(Pais pais)
    {
        this(pais.getNome(), pais.getCapital(), pais.getContinente(), pais.getPopulacao());
    }

    

}
