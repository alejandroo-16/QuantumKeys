-- Insertar datos en la tabla usuario
INSERT INTO usuario (id_user, username, person_name, first_name, last_name, birthdate, email, password,country,profile_picture)
VALUES
(1,'mrivera', 'Maria', 'Rivera', 'Lopez', '1990-04-12', 'maria.rivera@example.com', 'pass1234', 'Mexico',null),
(2,'jgarcia', 'Jose', 'Garcia', 'Martinez', '1988-11-08', 'jose.garcia@example.com', 'securepass', 'Spain',null),
(3,'menganito123', 'Meganito', 'Sanchez', 'Martinez', '1948-01-07', 'menganito.sanchez@example.com', '123456', 'Chad',null);

-- Insertar datos en la tabla administrador
INSERT INTO administrador (id_user, id_product)
VALUES
(1, 2),
(2, 1);

-- Insertar datos en la tabla cliente
INSERT INTO cliente (id_user)
VALUES
(3);

-- Insertar datos en la tabla carro
INSERT INTO carro (id_carro, total_price, total_products)
VALUES
(1,35.35, 3),
(2,134.34,4),
(3,13.23, 1);

-- Insertar datos en la tabla item-carro
INSERT INTO item_carro (id_item_carro, cantidad)
VALUES
(1,4),
(2,6),
(3,5);

-- Insertar datos en la tabla contiene
INSERT INTO contiene (id_item_carro, id_item)
VALUES
(4,1),
(6,2),
(5,3);

-- Insertar datos en la tabla producto
INSERT INTO producto (id_product,name_product, release_date, recommended_requirements, minumum_requirements, platform_name, game_description, original_price, discounted_price, game_score, picture_developer, picture_game,game_distributor,game_developer)
VALUES
(1,'Minecraft', '2023-10-01', '8GB RAM, GTX 1080, 50GB Storage', '4GB RAM, GTX 660, 20GB Storage', 'Quantum Studios', 'Un emocionante juego de aventuras en mundos paralelos.',15.00,10.00,4.9,'foto_desarrolladora_quantum','foto_minecraft','PC','GameWorld'),
(2,'GTAVI', '2022-05-15', '16GB RAM, RTX 2070, 100GB Storage', '8GB RAM, GTX 1050, 50GB Storage', 'Galaxy Devs','Un simulador de exploración espacial con misiones dinámicas.',20.00,15.00,5.0,'foto_desarrolaldora_galaxy','foto_gta6','PC','Star Games');

-- Insertar datos en la tabla genero
INSERT INTO genero (id_genre, genre_name)
VALUES
(10,'Survival'),
(11,'Shooter'),
(12, 'Action'),
(13,'Adventure');

-- Insertar datos en la tabla tiene
INSERT INTO tiene (id_genre, id_product)
VALUES
(10, 1),
(13, 1),
(12, 2);

SELECT a.id_user
FROM administrador a JOIN producto p ON a.id_product = p.id_product
JOIN tiene t ON p.id_product = t.id_product
GROUP BY a.id_user
HAVING COUNT(t.id_genre) >= 1;
