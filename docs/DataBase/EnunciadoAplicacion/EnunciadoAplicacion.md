# QUANTUM KEYS 

---

## Enunciado del problema

Tenemos una aplicación web en la que se venderán claves de videojuegos de distintos géneros y plataformas. Necesitamos que la página sea interactiva, permitiendo la introducción y extracción de datos. La base de datos debe gestionar información de usuarios, productos, géneros, reseñas, lista de deseados y cesta de compras.

En cuanto a los usuarios, será necesario almacenar su identificador, nombre, apellido, fecha de nacimiento, país, nombre de usuario, correo electrónico, contraseña e imagen de perfil. Estos usuarios pueden ser clientes, vendedores o administradores, con la particularidad de que un mismo usuario puede ser cliente y vendedor simultáneamente, pero no administrador. Para los vendedores, además se requiere almacenar la cantidad de claves vendidas y su puntuación como vendedor.

Para los productos, es preciso almacenar el identificador del producto, nombre, desarrollador del juego, distribuidor, fecha de lanzamiento, descripción del juego, plataforma, precio original, precio con descuento, puntuación del juego, así como los requisitos mínimos y recomendados.

En cuanto a los géneros, se debe almacenar el identificador y nombre del género.

Las reseñas deben incluir un identificador único, contenido de la reseña, fecha, votos positivos y negativos.

La lista de deseados simplemente debe almacenar su identificador único.

Finalmente, la cesta de compras debe registrar un identificador y el precio total de los productos en la misma.

---

## Relaciones:

### Usuarios

· Usuario puede ser cliente, vendedor o admin y un cliente no puede ser ni vendedor ni admin, y viceversa.

· Un cliente puede no tener ninguna relacion o muchas con productos.

· Un vendedor tiene que como minimo relacionarse una vez con productos.

· Un vendedor puedo no tener ninguna o muchas reseñas.

· Un administrador puede no tener ninguna relacion con o muchas con productos.

· Un cliente puede no tener ninguna o muchas relaciones con reseña.

· Un cliente debe tener como minimo y como maximo un relacion con lista de deseados.

· Un cliente debe teneer como minimo y como maximo una relacion con Cesta

### Productos

· Un producto puede no tener ninguna relacion o muchas con cliente o admin, pero debe tener como minima una con vendedor.

· Un producto debe tener como minimo uno y como maximo muchos generos.

· Un producto puede no tener ninguna o muchas reseñas.

· Un producto puede no estar en ninguna o muchas listas de deseados.

· Un producto puede no estar en ninguna o muchas cestas.

### Generos

· Un genero debe tener como minimo una relacion y maximo muchos con producto.

### Reseñas

· Una reseña debe tener como minimo y maximo una relacion con productos.
 
· Una reseña debe tener como minimo y maximo una relacion con vendedores.

· Una reseña debe tener como minimo y como maximo una relacion con clientes.

### Lista de deseados

· Una lista de deseados debe tener como minimo y maximo un usuario relacionado.

· Una lista de deseados puede no tener ninguno o muchos productos.

### Cesta

· Una cesta debe tener como minimo y maximo un usuario.

· Una cesta puede no tener ninguno o muchos productos

---






