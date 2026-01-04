create table pais(

	id bigint not null auto_increment,
	nome varchar(100) not null,
	capital varchar(100) not null,
    continente varchar(100) not null,
    populacao bigint,
	
	primary key(id)
	);