drop database if exists bd_quantumkeys;

create database if not exists bd_quantumkeys;

use bd_quantumkeys;

create table if not exists user(
	id_user int auto_increment primary key,
    username varchar(20) not null,
    person_name varchar(20) not null,
    first_name varchar(30) not null,
    last_name varchar(30),
    birthdate Date not null,
    email varchar(40) not null,
    password varchar(40) not null,
    country varchar(50) not null,
    profile_picture varchar(300),
    id_cart int references cart
);

/* Temporalmente Descartado
create table if not exists administrator(
	id_user int references user,
    id_product int references product,
    primary key(id_user, id_product)
);

create table if not exists client(
	id_user int primary key references user,
    id_cart int references cart
);
*/

create table if not exists cart(
	id_cart int auto_increment primary key,
	total_price decimal(10,2) not null,
	total_products int not null
);
create table if not exists item_cart (
	id_item_cart int auto_increment primary key,
    id_product int references product,
    amount int not null
);

create table if not exists contains(
	primary key (id_cart,id_item_cart),
	id_cart int references cart,
	id_item_cart int references item_cart
);
create table if not exists product(
	id_product int auto_increment primary key,
    name_product varchar(50) not null,
    release_date date not null,
    recommended_requirements varchar(200) not null,
    minumum_requirements varchar(200) not null,
	game_description varchar(2000) not null,
	original_price decimal(10,2) not null,
    discounted_price decimal(10,2),
	game_score decimal(3,2) not null,
	picture_developer varchar(255) not null,
	picture_game varchar(255) not null,
    game_distributor varchar(50) not null,
    game_developer varchar(50) not null,
 	picture_gameplay varchar(255) not null
);

create table if not exists genre(
	id_genre int auto_increment primary key,
    genre_name varchar(20) not null
);

create table if not exists product_genre(
	primary key (id_product,id_genre),
	id_genre int references genero,
    id_product int references producto
    
);

create table if not exists platform(
	id_platform int auto_increment primary key,
	platform_name varchar(50) not null,
    platform_picture longtext not null
);

create table if not exists product_platform(
	primary key (id_product,id_platform),
	id_platform int references platform,
    id_product int references producto
    
);

