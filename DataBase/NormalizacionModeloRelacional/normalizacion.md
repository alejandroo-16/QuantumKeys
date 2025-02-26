# Modelo Relacional Quantum Keys

#### Usuario = (id_user) + name + surname + username + email + password + [profile_picture] + birthdate + country
CP = (id_user)

VNN = (name)

VNN = (surname)

VNN = (username)

VNN = (email)

VNN = (password)

VNN = (birthdate)

VNN = (country)

#### Cliente = (id_user)
CP = (id_user)

CAj = (id_user) -> Usuario(id_user)

#### Vendedor = (id_user) + keys_sold + seller_score
CP = (id_user)

CAj = (id_user) -> Usuario(id_user)

VNN = (keys_sold)

VNN = (seller_score)

#### valora = id_review(id_user, id_user) + review_content + review_date + upvotes + downvotes
CP = (id_user, id_user) <!-- Es una PK Compuesta -->

CAj = (id_review) -> Cliente(id_user)

CAj = (id_review) -> Vendedor(id_user)

VNN = (review_content)

VNN = (review_date)

VNN = (upvotes)

VNN = (downvotes)

#### Adminstrador = (id_user)
CP = (id_user)

CAj = (id_user) -> Usuario(id_user)

#### Producto = (id_product) + name + game_developer + game_distributor + game_score + original_price + discounted_price + game_description + platform_name + minimun_requirements + recommended_requirements + release_date + id_genre
CP = (id_product)

CAj = (id_genre) -> Genre(id_genre)

VNN = (name)

VNN = (game_developer)

VNN = (game_distributor)

VNN = (game_score)

VNN = (original_price)

VNN = (discounted_price)

VNN = (game_description)

VNN = (platform_name)

VNN = (minimun_requirements)

VNN = (recommended_requirements)

VNN = (release_date)

#### puntua = id_review(id_user, id_product) + review_content + review_date + upvotes + downvotes
CP = id_review(id_user, id_product)

CAj = (id_user) -> Cliente(id_user)

CAj = (id_product) -> Producto(id_product)

VNN = (review_content)

VNN = (review_date)

VNN = (upvotes)

VNN = (downvotes)

#### Genero = (id_genre) + genre_name
CP = (id_genre)

VNN = (genre_name)

#### tiene = id_genre + id_product + total_genres
CP = (id_genre, id_product)

CAj = (id_genre) -> Genero(id_genre)

CAj = (id_product) -> Producto(id_product)

VNN = (total_genres)

#### almacena en cesta = id_user + id_product + total_price + total_products
CP = (id_user, id_product)

CAj = (id_user) -> Cliente(id_user)

CAj = (id_product) -> Producto(id_product)

VNN = (total_price)

VNN = (total_products)

#### marca como deseado = id_user + id_product + total_products
CP = (id_user, id_product)

CAj = (id_user) -> Administrador(id_user)

CAj = (id_prodcut) -> Producto(id_product)

VNN = (total_products)

---

### Aserciones

#### Asercion 2: 
Usuario(id_user) se contiene en Cliente(id_user) y Vendedor(id_user) y Administrador(id_user)

#### Asercion 3:
Cliente(id_user) a Vendedor(id_user) = No se contiene

#### Asercion 4:
Cliente(id_user) a Administrador(id_user) = No se contiene

#### Asercion 4:
Vendedor(id_user) a Administrador(id_user) = No se contiene

#### Asercion 1: 

Genero(id_genre) se contiene en tiene(id_genre)

---

# NORMALIZACION DE LAS TABLAS

¿1FN?
    -   Usuario = Lo cumple, no tiene atributos multivaluados ni compuestos
    -   Cliente = Lo cumple, no tiene atributos multivaluados ni compuestos
    -   Vendedor = Lo cumple, no tiene atributos multivaluados ni compuestos
    -   valora = Lo cumple, no tiene atributos multivaluados ni compuestos
    -   Administrador = Lo cumple, no tiene atributos multivaluados ni compuestos
    -   Producto = Lo cumple, no tiene atributos multivaluados ni compuestos
    -   puntua = Lo cumple, no tiene atributos multivaluados ni compuestos
    -   Genero = Lo cumple, no tiene atributos multivaluados ni compuestos
    -   tiene = Lo cumple, no tiene atributos multivaluados ni compuestos
    -   almacena en cesta= Lo cumple, no tiene atributos multivaluados ni compuestos
    -   marca como deseado = Lo cumple, no tiene atributos multivaluados ni compuestos

¿2FN?
    -   Usuario = Lo cumple, no hay clave primaria compuesta
    -   Cliente = Lo cumple, no hay clave primaria compuesta
    -   Vendedor = Lo cumple, no hay clave primaria compuesta
    -   valora = Lo cumple, hay clave primaria compuesta pero todos los atributos no clave dependen completamente de la clave primaria
    -   Administrador = Lo cumple, no hay clave primaria compuesta
    -   Producto = Lo cumple, no hay clave primaria compuesta
    -   puntua = Lo cumple, no hay clave primaria compuesta
    -   Genero = Lo cumple, no hay clave primaria compuesta
    -   tiene = Lo cumple, no hay clave primaria compuesta
    -   almacena en cesta = Lo cumple, no hay clave primaria compuesta
    -   marca como deseado = Lo cumple, no hay clave primaria compuesta

¿3FN?
    -   Usuario = Lo cumple, no tiene dependencias transitivas
    -   Cliente = Lo cumple, no tiene dependencias transitivas
    -   valora = Lo cumple, no tiene dependencias transitivas
    -   Administrador = Lo cumple, no tiene dependencias transitivas
    -   Producto = Lo cumple, no tiene dependencias transitivas
    -   puntua = Lo cumple, no tiene dependencias transitivas
    -   Genero = Lo cumple, no tiene dependencias transitivas
    -   tiene = Lo cumple, no tiene dependencias transitivas
    -   almacena en cesta = Lo cumple, no tiene dependencias transitivas
    -   marca como deseado = Lo cumple, no tiene dependencias transitivas
