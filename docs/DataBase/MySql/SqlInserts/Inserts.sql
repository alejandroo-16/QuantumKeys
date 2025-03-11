-- Insertar datos en la tabla usuario
INSERT INTO usuario (id_user, username, person_name, first_name, last_name, birthdate, email, password,country,profile_picture)
VALUES
(1,'mrivera', 'Maria', 'Rivera', 'Lopez', '1990-04-12', 'maria.rivera@example.com', 'pass1234', 'Mexico',null),
(2,'jgarcia', 'Jose', 'Garcia', 'Martinez', '1988-11-08', 'jose.garcia@example.com', 'securepass', 'Spain',null),
(3,'menganito123', 'Meganito', 'Sanchez', 'Martinez', '1948-01-07', 'menganito.sanchez@example.com', '123456', 'Chad',null),
(4,'fulanito34', 'fulanito', 'Perez', 'Garcia', '2005-03-07', 'fulanaito.perez@example.com', 'contraseña13', 'Italy',null);

-- Insertar datos en la tabla administrador
INSERT INTO administrador (id_user, id_product)
VALUES
(1, 1),
(1, 3),
(2, 2),
(2, 4);


-- Insertar datos en la tabla cliente
INSERT INTO cliente (id_user)
VALUES
(3),
(4);

-- Insertar datos en la tabla carro
INSERT INTO carro (id_carro, total_price, total_products)
VALUES
(1,35.35, 3),
(2,134.34,4),
(3,13.23, 1),
(4,234.23, 7);

-- Insertar datos en la tabla item-carro
INSERT INTO item_carro (id_item_carro, cantidad)
VALUES
(1,4),
(2,6),
(3,5),
(4,8);


-- Insertar datos en la tabla contiene
INSERT INTO contiene (id_item_carro, id_carro)
VALUES
(1,1),
(2,2),
(3,3),
(4,4);

-- Insertar datos en la tabla producto
INSERT INTO producto (id_product,name_product, release_date, recommended_requirements, minumum_requirements, platform_name, game_description, original_price, discounted_price, game_score, picture_developer, picture_game,game_distributor,game_developer)
VALUES
(1,'Minecraft', '2023-10-01', '8GB RAM, GTX 1080, 50GB Storage', '4GB RAM, GTX 660, 20GB Storage', 'Quantum Studios', 'Un emocionante juego de aventuras en mundos paralelos.',15.00,10.00,4.9,'foto_desarrolladora_quantum','foto_minecraft','PC','GameWorld'),
(2,'GTAVI', '2022-05-15', '16GB RAM, RTX 2070, 100GB Storage', '8GB RAM, GTX 1050, 50GB Storage', 'Galaxy Devs','Un simulador de exploración espacial con misiones dinámicas.',20.00,15.00,5.0,'foto_desarrolaldora_galaxy','foto_gta6','PC','Star Games'),
(3,'Kingdom Come: Deliverance II', '2025-02-04', '32GB RAM, RTX 4070, 100GB Storage', '16GB RAM, GTX 1060(6GB), 100GB Storage', 'Deep Silver','A thrilling story-driven action RPG, with a rich open world, set in 15th century Medieval Europe. Experience the ultimate medieval adventure.',60.99,80.00,4.5,'foto_desarrolaldora_deepsilver','foto_kingdomCome','PC','Warhorse Studios'),
(4,'Far Cry 5', '2018-03-27', '8GB RAM, GTX 970, 40GB Storage', '8GB RAM, GTX 670, 40GB Storage', 'Ubisoft','es un videojuego de acción-aventura en primera persona desarrollado por Ubisoft Montreal y publicado por Ubisoft.',9.25,60.00,5.0,'foto_desarrolaldora_ubisoft','foto_farcry5','PC','Ubisoft Montreal,Red Storm');

-- Insertar datos en la tabla genero
INSERT INTO genero (id_genre, genre_name)
VALUES
(10,'Survival'),
(11,'Shooter'),
(12, 'Action'),
(13,'Adventure'),
(14,'RPG');

-- Insertar datos en la tabla tiene
INSERT INTO tiene (id_genre, id_product)
VALUES
(10, 1),
(12, 1),
(13, 1),
(12, 2),
(10, 2),
(11, 2),
(13, 2),
(12, 3),
(13, 3),
(14, 3),
(12, 4),
(13, 4);

SELECT a.id_user
FROM administrador a JOIN producto p ON a.id_product = p.id_product
JOIN tiene t ON p.id_product = t.id_product
GROUP BY a.id_user
HAVING COUNT(t.id_genre) >= 1;

SELECT u.username
FROM usuario u
JOIN administrador a ON u.id_user = a.id_user;

SELECT *
FROM administrador;
