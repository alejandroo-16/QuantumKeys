drop database if exists bd_quantumkeys;

create database if not exists bd_quantumkeys;

use bd_quantumkeys;

create table if not exists usuario(
	id_user int auto_increment primary key,
    username varchar(20) not null,
    person_name varchar(20) not null,
    first_name varchar(30) not null,
    last_name varchar(30),
    birthdate Date not null,
    email varchar(40) not null,
    password varchar(40) not null,
    country varchar(50) not null,
    profile_picture varchar(300) /* seria not null pero no sabemos como insertar imagenes*/
);

create table if not exists administrador(
	id_user int primary key references usuario,
    id_product int references producto
);


create table if not exists cliente(
	id_user int primary key references usuario,
    id_carro int references carro
);

create table if not exists carro(
	id_carro int auto_increment primary key,
	total_price decimal(10,2) not null,
	total_products int not null
);
create table if not exists item_carro (
	id_item_carro int auto_increment primary key,
    id_product int references producto,
    cantidad int not null
);

create table if not exists contiene (
	primary key (id_carro,id_item_carro),
	id_carro int references carro,
	id_item_carro int references item_carro
);
create table if not exists producto(
	id_product int auto_increment primary key,
    name_product varchar(50) not null,
    release_date date not null,
    recommended_requirements varchar(200) not null,
    minumum_requirements varchar(200) not null,
	platform_name varchar(20) not null,
	game_description varchar(200) not null,
	original_price decimal(10,2) not null,
    discounted_price decimal(10,2),
	game_score decimal(3,2) not null,
	picture_developer varchar(50) not null,
	picture_game varchar(50) not null,
    game_distributor varchar(50) not null,
    game_developer varchar(50) not null 	
);

create table if not exists genero(
	id_genre int auto_increment primary key,
    genre_name varchar(20) not null
);

create table if not exists tiene(
	primary key (id_product,id_genre),
	id_genre int references genero,
    id_product int references producto,
    total_genres int not null
    
);

