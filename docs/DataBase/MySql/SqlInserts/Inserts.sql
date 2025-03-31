-- Insertar datos en la tabla usuario
INSERT INTO usuario (id_user, username, person_name, first_name, last_name, birthdate, email, password,country,profile_picture)
VALUES
(1,'mrivera', 'Maria', 'Rivera', 'Lopez', '1990-04-12', 'maria.rivera@example.com', 'pass1234', 'Mexico',null),
(2,'jgarcia', 'Jose', 'Garcia', 'Martinez', '1988-11-08', 'jose.garcia@example.com', 'securepass', 'Spain',null),
(3,'menganito123', 'Meganito', 'Sanchez', 'Martinez', '1948-01-07', 'menganito.sanchez@example.com', '123456', 'Chad',null),
(4,'fulanito34', 'fulanito', 'Perez', 'Garcia', '2005-03-07', 'fulanaito.perez@example.com', 'contraseña13', 'Italy',null);

-- Insertar datos en la tabla producto
INSERT INTO producto (id_product,name_product, release_date, recommended_requirements, minumum_requirements, platform_name, game_description, original_price, discounted_price, game_score, picture_developer, picture_game,game_distributor,game_developer)
VALUES
(1,'Minecraft', '2023-10-01', '8GB RAM, GTX 1080, 50GB Storage', '4GB RAM, GTX 660, 20GB Storage', 'Quantum Studios', 'Un emocionante juego de aventuras en mundos paralelos.',15.00,10.00,4.9,'foto_desarrolladora_quantum','/img/frontpage/minecraft.jpg','PC','GameWorld'),
(2,'GTAVI', '2022-05-15', '16GB RAM, RTX 2070, 100GB Storage', '8GB RAM, GTX 1050, 50GB Storage', 'Galaxy Devs','Un simulador de exploración espacial con misiones dinámicas.',20.00,15.00,5.0,'foto_desarrolaldora_galaxy','/img/frontpage/grand-theft-auto-vi_portada.jpg','PC','Star Games'),
(3,'Kingdom Come: Deliverance II', '2025-02-04', '32GB RAM, RTX 4070, 100GB Storage', '16GB RAM, GTX 1060(6GB), 100GB Storage', 'Deep Silver','A thrilling story-driven action RPG, with a rich open world, set in 15th century Medieval Europe. Experience the ultimate medieval adventure.',60.99,80.00,4.5,'foto_desarrolaldora_deepsilver','/img/frontpage/kingdom-come-deliverance-ii_portada.jpg','PC','Warhorse Studios'),
(4,'Far Cry 5', '2018-03-27', '8GB RAM, GTX 970, 40GB Storage', '8GB RAM, GTX 670, 40GB Storage', 'Ubisoft','es un videojuego de acción-aventura en primera persona desarrollado por Ubisoft Montreal y publicado por Ubisoft.',9.25,60.00,5.0,'foto_desarrolaldora_ubisoft','/img/frontpage/far-cry-5-pc-juego-ubisoft-connect-europe-cover.jpg','PC','Ubisoft Montreal,Red Storm'),
(5, 'Like a Dragon: Pirate Yakuza in Hawaii', '2025-02-21', '16GB RAM, RTX 2070, 100GB Storage', '8GB RAM, GTX 1050, 50GB Storage', 'Ryu Ga Gotoku Studio', 'Un emocionante juego de acción-aventura con temática pirata, protagonizado por Goro Majima, explorando islas y enfrentando combates épicos.', 59.99, 49.99, 4.8, 'foto_desarrolaldora_ryugagotoku', '/img/frontpage/like-a-dragon-pirate-yakuza-in-hawaii-pc-juego-steam-europe-cover.jpg', 'PC', 'SEGA'),
(6, 'The Last of Us', '2013-06-14', '8GB RAM, GTX 970, 50GB Storage', '4GB RAM, GTX 660, 20GB Storage', 'Naughty Dog', 'Un juego de acción-aventura postapocalíptico donde los jugadores controlan a Joel, un contrabandista, y a Ellie, una adolescente, mientras atraviesan un Estados Unidos devastado.', 59.99, 39.99, 4.9, '/img/developer/Naughtydog.jpg', '/img/frontpage/The-Last-of-Us-Part-1-image.jpg', 'Sony Interactive Entertainment', 'Naughty Dog, Iron Galaxy Studios'),
(7, 'Assassin''s Creed Rogue', '2014-11-11', '4GB RAM, GTX 560, 12GB Storage', '2GB RAM, GTX 460, 8GB Storage', 'Ubisoft Sofia', 'Un juego de acción-aventura y sigilo ambientado durante la Guerra de los Siete Años, donde los jugadores controlan a Shay Patrick Cormac, un Asesino que se convierte en Templario.', 59.99, 39.99, 4.5, 'foto_desarrolaldora_ubisoft', '/img/frontpage/assassin-s-creed-rogue-pc-cover.jpg', 'PlayStation, Xbox, PC', 'Ubisoft'),
(8, 'The Binding of Isaac: Rebirth', '2014-11-04', '2GB RAM, OpenGL 2.1, 500MB Storage', '1GB RAM, OpenGL 2.0, 300MB Storage', 'Nicalis', 'Un roguelike de acción donde los jugadores acompañan a Isaac en su huida de su madre, enfrentándose a criaturas misteriosas y descubriendo secretos en mazmorras generadas aleatoriamente.', 14.99, 9.99, 4.8, 'foto_desarrolaldora_nicalis', '/img/frontpage/juego-steam-the-binding-of-isaac-rebirth-cover.jpg', 'PC, PlayStation, Xbox, Nintendo Switch', 'Nicalis'),
(9, 'Lethal Company', '2023-10-23', '8GB RAM, GTX 1050, 20GB Storage', '4GB RAM, GTX 750, 10GB Storage', 'Zeekerss', 'Un juego de terror cooperativo donde los jugadores recolectan chatarra en lunas abandonadas mientras evitan trampas y monstruos, trabajando para cumplir cuotas de ganancias.', 19.99, 14.99, 4.6, 'foto_desarrolaldora_zeekerss', '/img/frontpage/lethal-company-pc-juego-steam-cover.jpg', 'PC', 'Zeekerss'),
(10, 'Resident Evil 4', '2005-01-11', '4GB RAM, GTX 760, 15GB Storage', '2GB RAM, GTX 660, 10GB Storage', 'Capcom', 'Un juego de terror y supervivencia donde Leon S. Kennedy debe rescatar a la hija del presidente en un pueblo europeo lleno de horrores.', 39.99, 29.99, 4.9, 'foto_desarrolaldora_capcom', '/img/frontpage/resident-evil-4-pc-juego-steam-europe-cover.jpg', 'PlayStation, Xbox, PC, Nintendo Switch', 'Capcom'),
(11, 'Heavy Rain', '2010-02-18', '4GB RAM, GTX 660, 35GB Storage', '2GB RAM, GTX 560, 20GB Storage', 'Quantic Dream', 'Un drama interactivo donde los jugadores controlan a cuatro personajes involucrados en el misterio del Asesino del Origami, tomando decisiones que afectan la narrativa.', 29.99, 19.99, 4.7, 'foto_desarrolaldora_quanticdream', '/img/frontpage/heavy-rain-pc-juego-steam-cover.jpg', 'PlayStation, PC', 'Sony Computer Entertainment'),
(12, 'Balatro', '2024-02-20', '1GB RAM, OpenGL 2.1, 150MB Storage', '512MB RAM, OpenGL 2.0, 100MB Storage', 'LocalThunk', 'Un roguelike de construcción de mazos donde los jugadores forman manos de póquer para superar rondas y derrotar enemigos.', 9.99, 4.99, 4.5, 'foto_desarrolaldora_localthunk', '/img/frontpage/balatro-pc-juego-steam-cover.jpg', 'PC, PlayStation, Xbox, Nintendo Switch, Mobile', 'Playstack');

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
