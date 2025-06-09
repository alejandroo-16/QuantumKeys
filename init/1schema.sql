DROP DATABASE IF EXISTS bd_quantumkeys;
CREATE DATABASE IF NOT EXISTS bd_quantumkeys;
USE bd_quantumkeys;

-- Tablas base
CREATE TABLE IF NOT EXISTS app_user (
	id_user INT AUTO_INCREMENT PRIMARY KEY,
	username VARCHAR(20) NOT NULL,
	gender VARCHAR(20) NOT NULL,
	person_name VARCHAR(20) NOT NULL,
	first_name VARCHAR(30) NOT NULL,
	last_name VARCHAR(30),
	birthdate DATE NOT NULL,
	email VARCHAR(40) NOT NULL,
	user_password VARCHAR(60) NOT NULL,
	country VARCHAR(50) NOT NULL,
	profile_picture VARCHAR(300)
);

CREATE TABLE IF NOT EXISTS cart (
	id_cart INT AUTO_INCREMENT PRIMARY KEY,
	total_price DECIMAL(10,2) NOT NULL,
	total_products INT NOT NULL
);

CREATE TABLE IF NOT EXISTS product (
	id_product INT AUTO_INCREMENT PRIMARY KEY,
	name_product VARCHAR(50) NOT NULL,
	release_date DATE NOT NULL,
	recommended_requirements VARCHAR(200) NOT NULL,
	minumum_requirements VARCHAR(200) NOT NULL,
	game_description VARCHAR(2000) NOT NULL,
	original_price DECIMAL(10,2) NOT NULL,
	discounted_price DECIMAL(10,2),
	game_score DECIMAL(3,2) NOT NULL,
	picture_developer VARCHAR(255) NOT NULL,
	picture_game VARCHAR(255) NOT NULL,
	game_distributor VARCHAR(50) NOT NULL,
	game_developer VARCHAR(50) NOT NULL,
	picture_gameplay VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS item_cart (
	id_item_cart INT AUTO_INCREMENT PRIMARY KEY,
	id_product INT,
	amount INT NOT NULL,
	FOREIGN KEY (id_product) REFERENCES product(id_product)
);

CREATE TABLE IF NOT EXISTS contains (
	id_cart INT,
	id_item_cart INT,
	PRIMARY KEY (id_cart, id_item_cart),
	FOREIGN KEY (id_cart) REFERENCES cart(id_cart),
	FOREIGN KEY (id_item_cart) REFERENCES item_cart(id_item_cart)
);

CREATE TABLE IF NOT EXISTS genre (
	id_genre INT AUTO_INCREMENT PRIMARY KEY,
	genre_name VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS product_genre (
	id_genre INT,
	id_product INT,
	PRIMARY KEY (id_product, id_genre),
	FOREIGN KEY (id_genre) REFERENCES genre(id_genre),
	FOREIGN KEY (id_product) REFERENCES product(id_product)
);

CREATE TABLE IF NOT EXISTS platform (
	id_platform INT AUTO_INCREMENT PRIMARY KEY,
	platform_name VARCHAR(50) NOT NULL,
	platform_picture LONGTEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS product_platform (
	id_platform INT,
	id_product INT,
	PRIMARY KEY (id_product, id_platform),
	FOREIGN KEY (id_platform) REFERENCES platform(id_platform),
	FOREIGN KEY (id_product) REFERENCES product(id_product)
);
