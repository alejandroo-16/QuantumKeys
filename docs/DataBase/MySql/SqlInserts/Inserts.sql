-- Insertar datos en la tabla usuario
INSERT INTO app_user (id_user, username, person_name, first_name, last_name, birthdate, email, user_password,country,profile_picture,gender)
VALUES
(1,'mrivera', 'Maria', 'Rivera', 'Lopez', '1990-04-12', 'maria.rivera@example.com', 'pass1234', 'Mexico',null,'Woman'),
(2,'jgarcia', 'Jose', 'Garcia', 'Martinez', '1988-11-08', 'jose.garcia@example.com', 'securepass', 'Spain',null,'Man'),
(3,'menganito123', 'Meganito', 'Sanchez', 'Martinez', '1948-01-07', 'menganito.sanchez@example.com', '123456', 'Chad',null,'Man'),
(4,'fulanito34', 'fulanito', 'Perez', 'Garcia', '2005-03-07', 'fulanaito.perez@example.com', 'contraseña13', 'Italy',null,'Man');

-- Insertar datos en la tabla producto
INSERT INTO product (id_product,name_product, release_date, recommended_requirements, minumum_requirements, game_description, original_price, discounted_price, game_score, picture_developer, picture_game,game_distributor,game_developer,picture_gameplay)
VALUES
(1,'Minecraft', '2023-10-01', '8GB RAM, GTX 1080, 50GB Storage', '4GB RAM, GTX 660, 20GB Storage', 'Minecraft es un videojuego de mundo abierto y tipo sandbox desarrollado por Mojang Studios. Se lanzó en 2011 y se ha convertido en uno de los juegos más populares de la historia. Su jugabilidad se basa en la exploración, la construcción, la supervivencia y la creatividad dentro de un mundo generado de manera procedural y compuesto por bloques.',14.99,9.99,4.9,'/img/developer/Mojang.png','/img/frontpage/minecraft-java-bedrock-edition-java-bedrock-edition-pc-juego-cover.jpg','PC','GameWorld','/img/gameplay/Minecraft/'),
(2,'Grand Theft Auto VI', '2022-05-15', '16GB RAM, RTX 2070, 100GB Storage', '8GB RAM, GTX 1050, 50GB Storage', 'El juego se desarrolla en el estado ficticio de Leonida, inspirado en Florida, y su ciudad principal es Vice City, una representación ficticia de Miami. Esta ubicación ya fue escenario en títulos anteriores como Grand Theft Auto: Vice City (2002). La trama sigue a Lucia, la primera protagonista femenina en la saga desde los juegos en 2D, y a su compañero masculino, en una narrativa que recuerda a la historia de Bonnie y Clyde.',19.99,14.99,4.99,'/img/developer/Rockstar.png','/img/frontpage/grand-theft-auto-vi_portada.jpg','PC','Star Games','/img/gameplay/GTAVI/'),
(3,'Kingdom Come: Deliverance II', '2025-02-04', '32GB RAM, RTX 4070, 100GB Storage', '16GB RAM, GTX 1060(6GB), 100GB Storage', '​Kingdom Come: Deliverance II es la secuela del aclamado juego de rol medieval desarrollado por Warhorse Studios y publicado por Deep Silver. Lanzado el 4 de febrero de 2025 para PlayStation 5, Windows y Xbox Series X/S, el juego ha recibido críticas favorables y ha vendido dos millones de copias en sus primeras dos semanas.',79.99,59.99,4.5,'/img/developer/Warhorse.jpg','/img/frontpage/kingdom-come-deliverance-ii_portada.jpg','PC','Warhorse Studios','/img/gameplay/KingdomComeDeliveranceII/'),
(4,'Far Cry 5', '2018-03-27', '8GB RAM, GTX 970, 40GB Storage', '8GB RAM, GTX 670, 40GB Storage', 'Far Cry 5 es un videojuego de disparos en primera persona (FPS) desarrollado por Ubisoft Montreal y publicado por Ubisoft en 2018. Es la quinta entrega principal de la saga Far Cry y se ambienta en Hope County, Montana, una región ficticia de EE.UU. dominada por una secta fanática llamada La Puerta del Edén.',59.99,9.25,4.99,'/img/developer/Bugisoft.jpg','/img/frontpage/far-cry-5-pc-juego-ubisoft-connect-europe-cover.jpg','PC','Ubisoft Montreal,Red Storm','/img/gameplay/FarCry5/'),
(5, 'Like A Dragon: Pirate Yakuza In Hawaii', '2025-02-21', '16GB RAM, RTX 2070, 100GB Storage', '8GB RAM, GTX 1050, 50GB Storage', 'La historia sigue a Goro Majima, un exmiembro de la Yakuza que, tras perder la memoria, se encuentra en una isla cercana a Hawái. Allí, se convierte en capitán de una tripulación pirata en busca del legendario tesoro Esperanza. A lo largo de su aventura, Majima recluta a diversos personajes, incluyendo a Noah Rich, un joven que lo ayuda en su travesía.', 59.99, 49.99, 4.8, '/img/developer/SEGA.webp', '/img/frontpage/like-a-dragon-pirate-yakuza-in-hawaii-pc-juego-steam-europe-cover.jpg', 'PC', 'SEGA','/img/gameplay/LikeADragonPirateYakuzaInHawaii/'),
(6, 'The Last Of Us: Part I', '2013-06-14', '8GB RAM, GTX 970, 50GB Storage', '4GB RAM, GTX 660, 20GB Storage', 'La historia sigue a Joel, un hombre endurecido por la vida, y a Ellie, una joven que parece ser la clave para la cura de una pandemia apocalíptica causada por un hongo mutante llamado Cordyceps. Después de que el mundo se ve devastado por la infección, los sobrevivientes viven en condiciones extremas y enfrentan tanto a los infectados como a otros humanos hostiles.', 59.99, 39.99, 4.9, '/img/developer/Naughtydog.jpg', '/img/frontpage/The-Last-of-Us-Part-1-image.jpg', 'Sony Interactive Entertainment', 'Naughty Dog, Iron Galaxy Studios', '/img/gameplay/TheLastOfUsPartI/'),
(7, 'Assassin''s Creed Rogue', '2014-11-11', '4GB RAM, GTX 560, 12GB Storage', '2GB RAM, GTX 460, 8GB Storage', 'La historia de Assassin''s Creed Rogue se sitúa en el siglo XVIII, durante la Guerra de los Siete Años, y sigue la vida de Shay Patrick Cormac, un joven Asesino que se convierte en Templario tras una serie de traiciones y eventos que cambian su lealtad.', 59.99, 39.99, 4.5, '/img/developer/Bugisoft.jpg', '/img/frontpage/assassin-s-creed-rogue-pc-cover.jpg', 'PlayStation, Xbox, PC', 'Ubisoft','/img/gameplay/AssassinsCreedRogue/'),
(8, 'The Binding Of Isaac: Rebirth', '2014-11-04', '2GB RAM, OpenGL 2.1, 500MB Storage', '1GB RAM, OpenGL 2.0, 300MB Storage', 'El juego sigue a Isaac, un niño que, tras recibir un mensaje de Dios, es encerrado en su sótano por su madre, quien tiene la intención de sacrificarlo. A lo largo de las mazmorras que explora, Isaac se enfrenta a enemigos grotescos, jefes aterradores y desentraña una historia perturbadora sobre su vida y su madre.', 14.99, 9.99, 4.8, '/img/developer/Nicalis.png', '/img/frontpage/juego-steam-the-binding-of-isaac-rebirth-cover.jpg', 'PC, PlayStation, Xbox, Nintendo Switch', 'Nicalis','/img/gameplay/TheBindingOfIsaacRebirth/'),
(9, 'Lethal Company', '2023-10-23', '8GB RAM, GTX 1050, 20GB Storage', '4GB RAM, GTX 750, 10GB Storage', 'En Lethal Company, los jugadores asumen el papel de un grupo de trabajadores que son enviados a explorar lugares inquietantes, como mansiones, hospitales o fábricas abandonadas, con el objetivo de recolectar objetos o completar tareas misteriosas. A medida que exploran estos entornos oscuros y llenos de secretos, los jugadores se enfrentan a entidades paranormales que acechan en las sombras. La historia es más bien ambiental y se desarrolla a medida que los jugadores exploran el mundo y descubren pistas sobre los oscuros sucesos que ocurrieron en esos lugares. Sin embargo, el foco principal del juego no es la narrativa, sino la experiencia de terror psicológico y la cooperación entre jugadores.', 19.99, 14.99, 4.6, '/img/developer/Zeekerss.png', '/img/frontpage/lethal-company-pc-juego-steam-cover.jpg', 'PC', 'Zeekerss','/img/gameplay/LethalCompany/'),
(10, 'Resident Evil 4', '2005-01-11', '4GB RAM, GTX 760, 15GB Storage', '2GB RAM, GTX 660, 10GB Storage', 'La historia de Resident Evil 4 sigue a Leon S. Kennedy, un agente especial del gobierno de EE.UU., quien es enviado a una remota aldea en España para rescatar a Ashley Graham, la hija del presidente de EE.UU., que ha sido secuestrada por una misteriosa secta conocida como Los Illuminados. A medida que Leon avanza en su misión, descubre que la secta está relacionada con un virus parasitario conocido como Las Plagas, que transforma a los humanos en monstruos peligrosos. La misión de rescate se convierte rápidamente en una lucha por la supervivencia mientras Leon combate tanto a los aldeanos poseídos como a criaturas monstruosas.', 39.99, 29.99, 4.9, '/img/developer/Capcom.png', '/img/frontpage/resident-evil-4-pc-juego-steam-europe-cover.jpg', 'PlayStation, Xbox, PC, Nintendo Switch', 'Capcom','/img/gameplay/RedidentEvil4/'),
(11, 'Heavy Rain', '2010-02-18', '4GB RAM, GTX 660, 35GB Storage', '2GB RAM, GTX 560, 20GB Storage', 'La trama de Heavy Rain se centra en la desaparición de un niño y la posterior investigación que involucra a varios personajes con vidas entrelazadas. La historia está impulsada por una serie de giros dramáticos y giros narrativos, mientras los personajes luchan por resolver el misterio de El Asesino del Origami, un criminal que secuestra a niños y los mata en condiciones espantosas.', 29.99, 19.99, 4.7, '/img/developer/Quantic.webp', '/img/frontpage/heavy-rain-pc-juego-steam-cover.jpg', 'PlayStation, PC', 'Sony Computer Entertainment','/img/gameplay/HeavyRain/'),
(12, 'Balatro', '2024-02-20', '1GB RAM, OpenGL 2.1, 150MB Storage', '512MB RAM, OpenGL 2.0, 100MB Storage', 'Balatro es un videojuego roguelike de construcción de mazos de baraja inglesa desarrollado por LocalThunk y publicado por Playstack. El juego consiste en la superación de unas rondas llamadas ciegas, obteniendo un determinado número de puntos, que se consiguen jugando manos de póquer. Al batirlas, los jugadores ganan dinero, que pueden gastar en cartas comodín con una variedad de efectos. Al igual que en otros juegos del género roguelike, el jugador gana mediante una combinación de "estrategia, riesgo y recompensa, y un poco de suerte".', 9.99, 4.99, 4.5, '/img/developer/Playstack.png', '/img/frontpage/balatro-pc-juego-steam-cover.jpg', 'PC, PlayStation, Xbox, Nintendo Switch, Mobile', 'Playstack','/img/gameplay/Balatro/'),
(13, 'God Of War Ragnarok', '2022-11-09', '16GB RAM, NVIDIA GTX 1060, 100GB Storage', '8GB RAM, NVIDIA GTX 970, 70GB Storage', 'God of War Ragnarok es un videojuego de acción y aventuras desarrollado por Santa Monica Studio y publicado por Sony Interactive Entertainment. Es la secuela directa de God of War (2018) y continúa la historia de Kratos y su hijo Atreus mientras enfrentan el fin del mundo nórdico, el Ragnarök. El juego combina intensos combates cuerpo a cuerpo con exploración y narrativa profunda.', 59.99, 49.99, 4.8, '/img/developer/Santa.jpg', '/img/frontpage/God-of-War-ragnarok-background-image.jpg', 'PlayStation 5, PlayStation 4', 'Santa Monica Studio','/img/gameplay/GodOfWarRagnarok/'),
(14, 'Minecraft Legends', '2023-04-18', '8GB RAM, GTX 1650, 20GB Storage', '4GB RAM, Intel HD 520, 10GB Storage', 'Minecraft Legends es una reinterpretación estratégica del mundo de Minecraft, donde los jugadores lideran ejércitos en batallas en tiempo real contra los piglins, que amenazan con invadir el mundo superior. A diferencia del título original, aquí no solo se construye, sino que se comanda y se defiende. El jugador debe formar alianzas con criaturas familiares del universo de Minecraft, como gólems y aldeanos, para luchar en diferentes biomas y proteger la armonía del Overworld. Con mecánicas accesibles pero profundas, Minecraft Legends ofrece una experiencia táctica que mezcla creatividad con acción y estrategia en un universo ya querido por millones.', 39.99, 29.99, 4.3, '/img/developer/Mojang.png', '/img/frontpage/minecraft-legends-pc-juego-microsoft-store-europe-cover.jpg', 'Xbox Game Studios', 'Mojang Studios, Blackbird Interactive', '/img/gameplay/MinecraftLegends/'),
(15, 'The Last Of Us Part II Remastered', '2020-06-19', '16GB RAM, GTX 1070, 100GB Storage', '8GB RAM, GTX 960, 70GB Storage', 'The Last of Us Part II Remastered mejora la ya aclamada secuela de The Last of Us con gráficos renovados, tiempos de carga reducidos y nuevas funciones como el modo sinfónico y desafíos inéditos. La historia continúa con Ellie años después de los eventos del primer juego, ahora buscando justicia en un mundo devastado por la infección del Cordyceps. Su viaje está marcado por la violencia, el dolor y la pérdida, obligándola a enfrentarse a dilemas morales y emocionales. Con una narrativa cruda, actuaciones impecables y un diseño sonoro envolvente, esta versión remasterizada realza todos los aspectos del juego original.', 59.99, 49.99, 4.7, '/img/developer/Naughtydog.jpg', '/img/frontpage/the-last-of-us-part-ii-remastered-pc-juego-steam-europe-cover.jpg', 'Sony Interactive Entertainment', 'Naughty Dog', '/img/gameplay/TheLastOfUsIIRemastered/'),
(16, 'Far Cry 6', '2021-10-07', '16GB RAM, RTX 2060, 60GB Storage', '8GB RAM, GTX 960, 40GB Storage', 'En Far Cry 6, los jugadores se adentran en la isla caribeña ficticia de Yara, inspirada en Cuba, dominada por el régimen opresivo de Antón Castillo, interpretado por el actor Giancarlo Esposito. Como Dani Rojas, un guerrillero que se une a la revolución, deberás liberar al pueblo de la tiranía usando tácticas de guerra de guerrillas, armamento improvisado y vehículos personalizados. Con un vasto mundo abierto, múltiples regiones por explorar, y una historia cargada de simbolismo político, Far Cry 6 combina acción explosiva con una crítica social sobre el autoritarismo moderno.', 59.99, 34.99, 4.6, '/img/developer/Bugisoft.jpg', '/img/frontpage/far-cry-6-pc-juego-ubisoft-connect-europe-cover.jpg', 'Ubisoft', 'Ubisoft Toronto', '/img/gameplay/FarCry6/'),
(17, 'Assassin''s Creed Valhalla', '2020-11-10', '16GB RAM, GTX 1080, 100GB Storage', '8GB RAM, GTX 960, 60GB Storage', 'Assassin’s Creed Valhalla transporta al jugador a la era vikinga, en el papel de Eivor, un guerrero o guerrera noruego/a que lidera su clan desde Noruega hacia las tierras anglosajonas en busca de un nuevo hogar. El juego mezcla elementos de exploración, combate brutal, estrategia y gestión de asentamientos. Con una narrativa rica en mitología nórdica y conflictos políticos, el jugador se enfrenta tanto a enemigos humanos como a desafíos sobrenaturales. La relación de Eivor con los Asesinos y Templarios también se desarrolla en una trama que profundiza en los orígenes de la Hermandad. El juego ofrece elecciones significativas y múltiples finales.', 59.99, 39.99, 4.6, '/img/developer/Bugisoft.jpg', '/img/frontpage/assassin-s-creed-valhalla-pc-juego-ubisoft-connect-europe-cover.jpg', 'Ubisoft', 'Ubisoft Montreal', '/img/gameplay/AssassinsCreedValhalla/'),
(18, 'Hades II', '2025-04-01', '8GB RAM, GTX 1060, 20GB Storage', '4GB RAM, GTX 750 Ti, 15GB Storage', 'Hades II es la esperada secuela del galardonado Hades. En esta nueva entrega, los jugadores toman el control de Melinoë, princesa del Inframundo y hermana de Zagreus, en su misión de derrotar al titán Chronos, el dios del tiempo. El juego mantiene la estructura roguelike con combates fluidos, mejoras permanentes y decisiones tácticas que moldean cada intento. Nuevas habilidades, aliados divinos, y desafíos mitológicos enriquecen la jugabilidad. Con una dirección artística vibrante, narrativa ramificada y una banda sonora poderosa, Hades II se consolida como una obra maestra moderna del género de acción y roguelike.', 29.99, 24.99, 4.9, '/img/developer/Company-Logo_Supergiant-Games.png', '/img/frontpage/hades-ii-pc-juego-steam-cover.jpg', 'Supergiant Games', 'Supergiant Games', '/img/gameplay/HadesII/'),
(19, 'God Of War (2018)', '2018-04-20', '8GB RAM, GTX 1060, 70GB Storage', '6GB RAM, GTX 960, 50GB Storage', 'El reinicio de la saga God of War nos presenta a un Kratos más maduro, asentado en las tierras nórdicas tras abandonar Grecia. Junto a su hijo Atreus, emprende un viaje para esparcir las cenizas de su difunta esposa en la cima más alta de los nueve reinos. A lo largo del camino, ambos enfrentan criaturas mitológicas, dioses y sus propios traumas emocionales. La relación entre Kratos y Atreus es el núcleo emocional del juego, que equilibra acción brutal con narrativa introspectiva. Un sistema de combate renovado, puzles ambientales y un mundo interconectado elevan este título a la categoría de imprescindible.', 49.99, 29.99, 4.9, '/img/developer/Santa.jpg', '/img/frontpage/god-of-war-pc-juego-steam-europe-cover.jpg', 'Sony Interactive Entertainment', 'Santa Monica Studio', '/img/gameplay/GodOfWar(2018)/'),
(20, 'Cuphead: The Delicious Last Course', '2022-06-30', '4GB RAM, GTX 660, 4GB Storage', '2GB RAM, Intel HD Graphics, 2GB Storage', 'The Delicious Last Course expande el universo de Cuphead con una nueva isla, enemigos, armas y la introducción de Ms. Chalice como personaje jugable. La expansión mantiene la estética de dibujos animados de los años 30, con animaciones hechas a mano y música jazz en vivo. Cada jefe presenta patrones de ataque únicos y estilos visuales impresionantes. Esta entrega mejora el sistema de combate con nuevas habilidades y desafíos, ofreciendo contenido fresco tanto para veteranos como para nuevos jugadores. Es un homenaje al arte clásico y al diseño de juegos exigente y gratificante.', 19.99, 14.99, 4.7, '/img/developer/dd512d95ac2870c1e29064707d49719535179c5e_full.jpg', '/img/frontpage/cuphead-the-delicious-last-course-pc-mac-juego-steam-cover.jpg', 'Studio MDHR', 'Studio MDHR', '/img/gameplay/CupheadTheDeliciousLastCourse/'),
(21, 'Hogwarts Legacy', '2023-02-10', '16GB RAM, RTX 3060, 85GB Storage', '8GB RAM, GTX 960, 60GB Storage', 'Hogwarts Legacy transporta a los jugadores al mundo mágico del siglo XIX, mucho antes de los eventos de Harry Potter. En este RPG de mundo abierto, los jugadores crean su propio estudiante y son seleccionados por una de las casas de Hogwarts. Desde asistir a clases como Pociones y Defensa Contra las Artes Oscuras hasta explorar secretos en el Bosque Prohibido y Hogsmeade, el juego ofrece una inmersión profunda en el universo mágico. Además, incluye una trama original sobre una antigua magia que podría cambiar el destino del mundo mágico para siempre. Combina exploración, combate mágico y personalización.', 69.99, 49.99, 4.5, '/img/developer/Portkey_Games_logo.png', '/img/frontpage/hogwarts-legacy-pc-juego-steam-europe-us-canada-cover.jpg', 'Warner Bros. Games', 'Avalanche Software', '/img/gameplay/HogwartsLegacy/'),
(22, 'Elden Ring', '2022-02-25', '16GB RAM, GTX 1070, 60GB Storage', '8GB RAM, GTX 1060, 45GB Storage', 'Elden Ring, desarrollado por FromSoftware en colaboración con George R. R. Martin, redefine el género de los juegos de rol de acción. Ambientado en las Tierras Intermedias, el jugador asume el rol de un Sinluz en busca del Círculo de Elden para convertirse en el Señor del Círculo. El mundo está lleno de misterios, mazmorras ocultas y enemigos imponentes. Con un enfoque no lineal, el jugador puede explorar libremente y descubrir su propia historia. El sistema de combate combina precisión, variedad de armas, magia y estrategia. Es un mundo hostil y hermoso a partes iguales.', 59.99, 44.99, 4.9, '/img/developer/FromSoftware-Logo.wine.png', '/img/frontpage/elden-ring-pc-juego-steam-europe-cover.jpg', 'Bandai Namco', 'FromSoftware', '/img/gameplay/EldenRing/'),
(23, 'Red Dead Redemption 2', '2018-10-26', '12GB RAM, GTX 1060, 150GB Storage', '8GB RAM, GTX 770, 100GB Storage', 'Red Dead Redemption 2 es una epopeya del Lejano Oeste protagonizada por Arthur Morgan, miembro de la banda de forajidos de Dutch van der Linde. El juego ofrece un mundo abierto inmersivo que recrea con detalle la vida en Estados Unidos a finales del siglo XIX. Desde ciudades industriales hasta llanuras salvajes, cada rincón está lleno de vida, historia y peligros. La narrativa está impregnada de dilemas morales, relaciones complejas y el ocaso del mundo fuera de la ley. Con mecánicas profundas de supervivencia, caza, combate y narrativa ramificada, RDR2 es una obra maestra de Rockstar Games.', 59.99, 39.99, 4.9, '/img/developer/Rockstar.png', '/img/frontpage/red-dead-redemption-2_portada.jpg', 'Rockstar Games', 'Rockstar Studios', '/img/gameplay/RedDeadRedemption2/');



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
(2, 12),
(8,13),
(13,13),
(10,13),
(9,13),
(3, 14),
(13, 14),
(6, 15),
(13, 15),
(7, 16),
(8, 16),
(11, 16),
(9, 17),
(13, 17),
(10, 17),
(2, 18),
(13, 18),
(13, 19),
(9, 19),
(10, 19),
(13, 20),
(9, 20),
(10, 21),
(9, 21),
(8, 21),
(10, 22),
(13, 22),
(9, 22),
(8, 23),
(9, 23),
(13, 23); 

INSERT INTO platform (id_platform, platform_name, platform_picture)
VALUES
(1,'PC', '<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="white" class="bi bi-display" viewBox="0 0 16 16">
  <path d="M0 4s0-2 2-2h12s2 0 2 2v6s0 2-2 2h-4q0 1 .25 1.5H11a.5.5 0 0 1 0 1H5a.5.5 0 0 1 0-1h.75Q6 13 6 12H2s-2 0-2-2zm1.398-.855a.76.76 0 0 0-.254.302A1.5 1.5 0 0 0 1 4.01V10c0 .325.078.502.145.602q.105.156.302.254a1.5 1.5 0 0 0 .538.143L2.01 11H14c.325 0 .502-.078.602-.145a.76.76 0 0 0 .254-.302 1.5 1.5 0 0 0 .143-.538L15 9.99V4c0-.325-.078-.502-.145-.602a.76.76 0 0 0-.302-.254A1.5 1.5 0 0 0 13.99 3H2c-.325 0-.502.078-.602.145"/>
</svg>'),
(2,'Xbox','<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="white" class="bi bi-xbox" viewBox="0 0 16 16">
  <path d="M7.202 15.967a8 8 0 0 1-3.552-1.26c-.898-.585-1.101-.826-1.101-1.306 0-.965 1.062-2.656 2.879-4.583C6.459 7.723 7.897 6.44 8.052 6.475c.302.068 2.718 2.423 3.622 3.531 1.43 1.753 2.088 3.189 1.754 3.829-.254.486-1.83 1.437-2.987 1.802-.954.301-2.207.429-3.239.33m-5.866-3.57C.589 11.253.212 10.127.03 8.497c-.06-.539-.038-.846.137-1.95.218-1.377 1.002-2.97 1.945-3.95.401-.417.437-.427.926-.263.595.2 1.23.638 2.213 1.528l.574.519-.313.385C4.056 6.553 2.52 9.086 1.94 10.653c-.315.852-.442 1.707-.306 2.063.091.24.007.15-.3-.319Zm13.101.195c.074-.36-.019-1.02-.238-1.687-.473-1.443-2.055-4.128-3.508-5.953l-.457-.575.494-.454c.646-.593 1.095-.948 1.58-1.25.381-.237.927-.448 1.161-.448.145 0 .654.528 1.065 1.104a8.4 8.4 0 0 1 1.343 3.102c.153.728.166 2.286.024 3.012a9.5 9.5 0 0 1-.6 1.893c-.179.393-.624 1.156-.82 1.404-.1.128-.1.127-.043-.148ZM7.335 1.952c-.67-.34-1.704-.705-2.276-.803a4 4 0 0 0-.759-.043c-.471.024-.45 0 .306-.358A7.8 7.8 0 0 1 6.47.128c.8-.169 2.306-.17 3.094-.005.85.18 1.853.552 2.418.9l.168.103-.385-.02c-.766-.038-1.88.27-3.078.853-.361.176-.676.316-.699.312a12 12 0 0 1-.654-.319Z"/>
</svg>'),
(3,'PlayStation','<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="white" class="bi bi-playstation" viewBox="0 0 16 16">
  <path d="M15.858 11.451c-.313.395-1.079.676-1.079.676l-5.696 2.046v-1.509l4.192-1.493c.476-.17.549-.412.162-.538-.386-.127-1.085-.09-1.56.08l-2.794.984v-1.566l.161-.054s.807-.286 1.942-.412c1.135-.125 2.525.017 3.616.43 1.23.39 1.368.962 1.056 1.356M9.625 8.883v-3.86c0-.453-.083-.87-.508-.988-.326-.105-.528.198-.528.65v9.664l-2.606-.827V2c1.108.206 2.722.692 3.59.985 2.207.757 2.955 1.7 2.955 3.825 0 2.071-1.278 2.856-2.903 2.072Zm-8.424 3.625C-.061 12.15-.271 11.41.304 10.984c.532-.394 1.436-.69 1.436-.69l3.737-1.33v1.515l-2.69.963c-.474.17-.547.411-.161.538.386.126 1.085.09 1.56-.08l1.29-.469v1.356l-.257.043a8.45 8.45 0 0 1-4.018-.323Z"/>
</svg>'),
(4,'Nintendo','<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="white" class="bi bi-nintendo-switch" viewBox="0 0 16 16">
  <path d="M9.34 8.005c0-4.38.01-7.972.023-7.982C9.373.01 10.036 0 10.831 0c1.153 0 1.51.01 1.743.05 1.73.298 3.045 1.6 3.373 3.326.046.242.053.809.053 4.61 0 4.06.005 4.537-.123 4.976-.022.076-.048.15-.08.242a4.14 4.14 0 0 1-3.426 2.767c-.317.033-2.889.046-2.978.013-.05-.02-.053-.752-.053-7.979m4.675.269a1.62 1.62 0 0 0-1.113-1.034 1.61 1.61 0 0 0-1.938 1.073 1.9 1.9 0 0 0-.014.935 1.63 1.63 0 0 0 1.952 1.107c.51-.136.908-.504 1.11-1.028.11-.285.113-.742.003-1.053M3.71 3.317c-.208.04-.526.199-.695.348-.348.301-.52.729-.494 1.232.013.262.03.332.136.544.155.321.39.556.712.715.222.11.278.123.567.133.261.01.354 0 .53-.06.719-.242 1.153-.94 1.03-1.656-.142-.852-.95-1.422-1.786-1.256"/>
  <path d="M3.425.053a4.14 4.14 0 0 0-3.28 3.015C0 3.628-.01 3.956.005 8.3c.01 3.99.014 4.082.08 4.39.368 1.66 1.548 2.844 3.224 3.235.22.05.497.06 2.29.07 1.856.012 2.048.009 2.097-.04.05-.05.053-.69.053-7.94 0-5.374-.01-7.906-.033-7.952-.033-.06-.09-.063-2.03-.06-1.578.004-2.052.014-2.26.05Zm3 14.665-1.35-.016c-1.242-.013-1.375-.02-1.623-.083a2.81 2.81 0 0 1-2.08-2.167c-.074-.335-.074-8.579-.004-8.907a2.85 2.85 0 0 1 1.716-2.05c.438-.176.64-.196 2.058-.2l1.282-.003v13.426Z"/>
</svg>');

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
(1, 12), (3, 12),
(1,13),(2,13),
(1, 14),
(1, 15),
(1, 16),
(2, 16),
(1, 17),
(2, 17),
(1, 18),
(1, 19),
(1, 20),
(2, 20),
(1, 21),
(1, 22),
(2, 22),
(1, 23),
(2, 23);                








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

/*CREACION DEL USUARIO PARA LA BASE DE DATOS Y SUS PERMISOS

CREATE USER 'quantumkeys'@'localhost' IDENTIFIED BY 'QuantumKeys12345';
GRANT USAGE ON *.* TO 'quantumkeys'@'localhost';
GRANT SELECT ON 'bd_quantumkeys'.* TO 'quantumkeys'@'localhost';
*/
