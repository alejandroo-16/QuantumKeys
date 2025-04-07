-- Insertar datos en la tabla usuario
INSERT INTO user (id_user, username, person_name, first_name, last_name, birthdate, email, password,country,profile_picture)
VALUES
(1,'mrivera', 'Maria', 'Rivera', 'Lopez', '1990-04-12', 'maria.rivera@example.com', 'pass1234', 'Mexico',null),
(2,'jgarcia', 'Jose', 'Garcia', 'Martinez', '1988-11-08', 'jose.garcia@example.com', 'securepass', 'Spain',null),
(3,'menganito123', 'Meganito', 'Sanchez', 'Martinez', '1948-01-07', 'menganito.sanchez@example.com', '123456', 'Chad',null),
(4,'fulanito34', 'fulanito', 'Perez', 'Garcia', '2005-03-07', 'fulanaito.perez@example.com', 'contraseña13', 'Italy',null);

-- Insertar datos en la tabla producto
INSERT INTO product (id_product,name_product, release_date, recommended_requirements, minumum_requirements, game_description, original_price, discounted_price, game_score, picture_developer, picture_game,game_distributor,game_developer,picture_gameplay)
VALUES
(1,'Minecraft', '2023-10-01', '8GB RAM, GTX 1080, 50GB Storage', '4GB RAM, GTX 660, 20GB Storage', 'Minecraft es un videojuego de mundo abierto y tipo sandbox desarrollado por Mojang Studios. Se lanzó en 2011 y se ha convertido en uno de los juegos más populares de la historia. Su jugabilidad se basa en la exploración, la construcción, la supervivencia y la creatividad dentro de un mundo generado de manera procedural y compuesto por bloques.',14.99,9.99,4.9,'foto_desarrolladora_quantum','/img/frontpage/minecraft-java-bedrock-edition-java-bedrock-edition-pc-juego-cover.jpg','PC','GameWorld','/img/gameplay/Minecraft/'),
(2,'GTAVI', '2022-05-15', '16GB RAM, RTX 2070, 100GB Storage', '8GB RAM, GTX 1050, 50GB Storage', 'El juego se desarrolla en el estado ficticio de Leonida, inspirado en Florida, y su ciudad principal es Vice City, una representación ficticia de Miami. Esta ubicación ya fue escenario en títulos anteriores como Grand Theft Auto: Vice City (2002). La trama sigue a Lucia, la primera protagonista femenina en la saga desde los juegos en 2D, y a su compañero masculino, en una narrativa que recuerda a la historia de Bonnie y Clyde.',19.99,14.99,4.99,'foto_desarrolaldora_galaxy','/img/frontpage/grand-theft-auto-vi_portada.jpg','PC','Star Games','/img/gameplay/GTAVI/'),
(3,'Kingdom Come: Deliverance II', '2025-02-04', '32GB RAM, RTX 4070, 100GB Storage', '16GB RAM, GTX 1060(6GB), 100GB Storage', '​Kingdom Come: Deliverance II es la secuela del aclamado juego de rol medieval desarrollado por Warhorse Studios y publicado por Deep Silver. Lanzado el 4 de febrero de 2025 para PlayStation 5, Windows y Xbox Series X/S, el juego ha recibido críticas favorables y ha vendido dos millones de copias en sus primeras dos semanas.',59.99,79.99,4.5,'foto_desarrolaldora_deepsilver','/img/frontpage/kingdom-come-deliverance-ii_portada.jpg','PC','Warhorse Studios','/img/gameplay/KingdomComeDeliveranceII/'),
(4,'Far Cry 5', '2018-03-27', '8GB RAM, GTX 970, 40GB Storage', '8GB RAM, GTX 670, 40GB Storage', 'Far Cry 5 es un videojuego de disparos en primera persona (FPS) desarrollado por Ubisoft Montreal y publicado por Ubisoft en 2018. Es la quinta entrega principal de la saga Far Cry y se ambienta en Hope County, Montana, una región ficticia de EE.UU. dominada por una secta fanática llamada La Puerta del Edén.',9.25,59.99,4.99,'foto_desarrolaldora_ubisoft','/img/frontpage/far-cry-5-pc-juego-ubisoft-connect-europe-cover.jpg','PC','Ubisoft Montreal,Red Storm','/img/gameplay/FarCry5/'),
(5, 'Like A Dragon: Pirate Yakuza In Hawaii', '2025-02-21', '16GB RAM, RTX 2070, 100GB Storage', '8GB RAM, GTX 1050, 50GB Storage', 'La historia sigue a Goro Majima, un exmiembro de la Yakuza que, tras perder la memoria, se encuentra en una isla cercana a Hawái. Allí, se convierte en capitán de una tripulación pirata en busca del legendario tesoro Esperanza. A lo largo de su aventura, Majima recluta a diversos personajes, incluyendo a Noah Rich, un joven que lo ayuda en su travesía.', 59.99, 49.99, 4.8, 'foto_desarrolaldora_ryugagotoku', '/img/frontpage/like-a-dragon-pirate-yakuza-in-hawaii-pc-juego-steam-europe-cover.jpg', 'PC', 'SEGA','/img/gameplay/LikeADragonPirateYakuzaInHawaii/'),
(6, 'The Last Of Us', '2013-06-14', '8GB RAM, GTX 970, 50GB Storage', '4GB RAM, GTX 660, 20GB Storage', 'La historia sigue a Joel, un hombre endurecido por la vida, y a Ellie, una joven que parece ser la clave para la cura de una pandemia apocalíptica causada por un hongo mutante llamado Cordyceps. Después de que el mundo se ve devastado por la infección, los sobrevivientes viven en condiciones extremas y enfrentan tanto a los infectados como a otros humanos hostiles.', 59.99, 39.99, 4.9, '/img/developer/Naughtydog.jpg', '/img/frontpage/The-Last-of-Us-Part-1-image.jpg', 'Sony Interactive Entertainment', 'Naughty Dog, Iron Galaxy Studios', '/img/gameplay/TheLastOfUs/'),
(7, 'Assassin''s Creed Rogue', '2014-11-11', '4GB RAM, GTX 560, 12GB Storage', '2GB RAM, GTX 460, 8GB Storage', 'La historia de Assassin''s Creed Rogue se sitúa en el siglo XVIII, durante la Guerra de los Siete Años, y sigue la vida de Shay Patrick Cormac, un joven Asesino que se convierte en Templario tras una serie de traiciones y eventos que cambian su lealtad.', 59.99, 39.99, 4.5, 'foto_desarrolaldora_ubisoft', '/img/frontpage/assassin-s-creed-rogue-pc-cover.jpg', 'PlayStation, Xbox, PC', 'Ubisoft','/img/gameplay/AssassinsCreedRogue/'),
(8, 'The Binding of Isaac: Rebirth', '2014-11-04', '2GB RAM, OpenGL 2.1, 500MB Storage', '1GB RAM, OpenGL 2.0, 300MB Storage', 'El juego sigue a Isaac, un niño que, tras recibir un mensaje de Dios, es encerrado en su sótano por su madre, quien tiene la intención de sacrificarlo. A lo largo de las mazmorras que explora, Isaac se enfrenta a enemigos grotescos, jefes aterradores y desentraña una historia perturbadora sobre su vida y su madre.', 14.99, 9.99, 4.8, 'foto_desarrolaldora_nicalis', '/img/frontpage/juego-steam-the-binding-of-isaac-rebirth-cover.jpg', 'PC, PlayStation, Xbox, Nintendo Switch', 'Nicalis','/img/gameplay/TheBindingOfIsaacRebirth/'),
(9, 'Lethal Company', '2023-10-23', '8GB RAM, GTX 1050, 20GB Storage', '4GB RAM, GTX 750, 10GB Storage', 'En Lethal Company, los jugadores asumen el papel de un grupo de trabajadores que son enviados a explorar lugares inquietantes, como mansiones, hospitales o fábricas abandonadas, con el objetivo de recolectar objetos o completar tareas misteriosas. A medida que exploran estos entornos oscuros y llenos de secretos, los jugadores se enfrentan a entidades paranormales que acechan en las sombras. La historia es más bien ambiental y se desarrolla a medida que los jugadores exploran el mundo y descubren pistas sobre los oscuros sucesos que ocurrieron en esos lugares. Sin embargo, el foco principal del juego no es la narrativa, sino la experiencia de terror psicológico y la cooperación entre jugadores.', 19.99, 14.99, 4.6, 'foto_desarrolaldora_zeekerss', '/img/frontpage/lethal-company-pc-juego-steam-cover.jpg', 'PC', 'Zeekerss','/img/gameplay/LethalCompany/'),
(10, 'Resident Evil 4', '2005-01-11', '4GB RAM, GTX 760, 15GB Storage', '2GB RAM, GTX 660, 10GB Storage', 'La historia de Resident Evil 4 sigue a Leon S. Kennedy, un agente especial del gobierno de EE.UU., quien es enviado a una remota aldea en España para rescatar a Ashley Graham, la hija del presidente de EE.UU., que ha sido secuestrada por una misteriosa secta conocida como Los Illuminados. A medida que Leon avanza en su misión, descubre que la secta está relacionada con un virus parasitario conocido como Las Plagas, que transforma a los humanos en monstruos peligrosos. La misión de rescate se convierte rápidamente en una lucha por la supervivencia mientras Leon combate tanto a los aldeanos poseídos como a criaturas monstruosas.', 39.99, 29.99, 4.9, 'foto_desarrolaldora_capcom', '/img/frontpage/resident-evil-4-pc-juego-steam-europe-cover.jpg', 'PlayStation, Xbox, PC, Nintendo Switch', 'Capcom','/img/gameplay/RedidentEvil4/'),
(11, 'Heavy Rain', '2010-02-18', '4GB RAM, GTX 660, 35GB Storage', '2GB RAM, GTX 560, 20GB Storage', 'La trama de Heavy Rain se centra en la desaparición de un niño y la posterior investigación que involucra a varios personajes con vidas entrelazadas. La historia está impulsada por una serie de giros dramáticos y giros narrativos, mientras los personajes luchan por resolver el misterio de El Asesino del Origami, un criminal que secuestra a niños y los mata en condiciones espantosas.', 29.99, 19.99, 4.7, 'foto_desarrolaldora_quanticdream', '/img/frontpage/heavy-rain-pc-juego-steam-cover.jpg', 'PlayStation, PC', 'Sony Computer Entertainment','/img/gameplay/HeavyRain/'),
(12, 'Balatro', '2024-02-20', '1GB RAM, OpenGL 2.1, 150MB Storage', '512MB RAM, OpenGL 2.0, 100MB Storage', 'Balatro es un videojuego roguelike de construcción de mazos de baraja inglesa desarrollado por LocalThunk y publicado por Playstack. El juego consiste en la superación de unas rondas llamadas ciegas, obteniendo un determinado número de puntos, que se consiguen jugando manos de póquer. Al batirlas, los jugadores ganan dinero, que pueden gastar en cartas comodín con una variedad de efectos. Al igual que en otros juegos del género roguelike, el jugador gana mediante una combinación de "estrategia, riesgo y recompensa, y un poco de suerte".', 9.99, 4.99, 4.5, 'foto_desarrolaldora_localthunk', '/img/frontpage/balatro-pc-juego-steam-cover.jpg', 'PC, PlayStation, Xbox, Nintendo Switch, Mobile', 'Playstack','/img/gameplay/Balatro/');

/* Descartados temporalmente
-- Insertar datos en la tabla administrator
INSERT INTO administrator (id_user, id_product)
VALUES
(1, 1),
(1, 3),
(2, 2),
(2, 4);


-- Insertar datos en la tabla client
INSERT INTO client (id_user)
VALUES
(3),
(4);
*/

-- Insertar datos en la tabla carro
INSERT INTO cart (id_cart, total_price, total_products)
VALUES
(1,35.35, 3),
(2,134.34,4),
(3,13.23, 1),
(4,234.23, 7);

-- Insertar datos en la tabla item-carro
INSERT INTO item_cart (id_item_cart, amount)
VALUES
(1,4),
(2,6),
(3,5),
(4,8);


-- Insertar datos en la tabla contiene
INSERT INTO contains (id_item_cart, id_cart)
VALUES
(1,1),
(2,2),
(3,3),
(4,4);

-- Insertar datos en la tabla genero
INSERT INTO genre (id_genre, genre_name)
VALUES
(1,'Survival Horror'),
(2,'Roguelike'),
(3, 'Sandbox'),
(4,'Third-person shooter'),
(5,'Interactive Thriller'),
(6,'Survival'),
(7,'Shooter'),
(8, 'Open World'),
(9,'Adventure'),
(10,'RPG'),
(11,'FPS'),
(12,'Dungeons'),
(13,'Action');

-- Insertar datos en la tabla tiene
INSERT INTO product_genre (id_genre, id_product)
VALUES
(3, 1),
(8, 1),  
(8, 2),
(7, 2),
(4, 2),  
(10, 3), 
(11, 4),
(8, 4),
(7, 4),
(10, 5),
(13, 5), 
(6, 6),
(13, 6),
(4, 6),
(1, 6),  
(9, 7),
(13, 7),
(4, 7),  
(2, 8),  
(1, 9),
(1, 10),
(4, 10),
(5, 11), 
(2, 12); 

INSERT INTO platform (id_platform, platform_name)
VALUES
(1,'PC'),
(2,'PlayStation 5'),
(3,'Nintendo'),
(4,'Xbox');

INSERT INTO product_platform (id_platform, id_product)
VALUES
(1, 1), (2, 1), (3, 1), (4, 1),  
(1, 2), (2, 2), (4, 2),          
(1, 3), (2, 3),                  
(1, 4), (2, 4), (4, 4),          
(1, 5), (2, 5),                  
(1, 6), (2, 6), (4, 6),          
(1, 7), (2, 7), (3, 7), (4, 7),  
(1, 8), (3, 8),                  
(1, 9), (2, 9),                  
(1, 10), (2, 10), (4, 10),       
(1, 11), (3, 11),                
(1, 12), (3, 12);                







/*
SELECT a.id_user
FROM administrator a JOIN product p ON a.id_product = p.id_product
JOIN tiene t ON p.id_product = t.id_product
GROUP BY a.id_user
HAVING COUNT(t.id_genre) >= 1;

SELECT u.username
FROM user u
JOIN administrator a ON u.id_user = a.id_user;

SELECT *
FROM administrator;
*/