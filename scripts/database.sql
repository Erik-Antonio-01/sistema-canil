drop table if exists RACAS cascade;

create table racas (
	RAC_ID INT,
	RAC_NOME VARCHAR(50),
	RAC_CARACTERISTICAS VARCHAR(100),
	PRIMARY KEY(RAC_ID)
);

select * from racas;

drop table if exists CACHORROS cascade;

create table cachorros (
	CAO_ID INT,
	CAO_RAC_ID INT,
	CAO_NOME VARCHAR(50),
	PRIMARY KEY (CAO_ID),
	FOREIGN KEY (CAO_RAC_ID) REFERENCES racas(RAC_ID) ON UPDATE CASCADE ON DELETE RESTRICT
);

select * from cachorros;
