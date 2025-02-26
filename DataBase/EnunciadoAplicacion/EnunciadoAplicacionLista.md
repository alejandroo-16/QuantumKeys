# Enunciado de la Base de Datos de la Aplicacion Web de claves de Juegos - Quantum Keys

## Planteamiento del problema
· Tenemos una aplicacion donde se van a vender claves de videojuegos de distintos generos y plataformas. Necesitaremos que la pagina sea interactiva permitiendo introducir y sacando datos. Tendremos gente que comprara claves y otras que las venderan.

### Usuarios
Tendremos un apartado de usuario que tendra que almacenar:
- id_user
- name
- surname
- birthdate
- country
- username
- email
- password
- profile_picture

Un usuario podra ser:
- cliente
- vendedor
- administrador

En un vendedor se almacenara lo siguiente:
- keys_sold
- seller_score

**- Un mismo usuario puede ser tanto un cliente como vendedor a la vez, pero no un administrador -**

### Productos
Tendremos un apartado de productos que tendra que almacenar:
- id_product
- name
- game_developer
- game_distributor
- release_date
- game_description
- platform_name
- original_price
- discounted_price
- game_score
- minimum_requirements
- recommended_requirements

### Generos
Tendremos un apartado de generos que tendra que almacenar:
- id_genre
- genre_name

### Reseñas
Tendremos un apartado de reseñas que tendra que almacenar:
- id_review
- review_content
- review_date
- upvotes
- downvotes

### Lista de deseados
Tendremos un apartado de Lista de deseados que tendra que almacenar:
- id_wishlist

### Cesta
Tendremos un apartado de cesta que tendra que almacenar:
- id_cart
- total_price
