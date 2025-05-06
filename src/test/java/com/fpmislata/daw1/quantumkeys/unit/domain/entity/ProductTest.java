package com.fpmislata.daw1.quantumkeys.unit.domain.entity;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.fpmislata.daw1.quantumkeys.domain.entity.Product;

public class ProductTest {
        Product baseProduct;

        @BeforeEach
        void Setup() {
                baseProduct = new Product();
        }

        @ParameterizedTest(name = "Product::constructor - id={0}, gameScore={1}, name={2}, gameDeveloper={3}, gameDistributor={4}, pictureGame={5}, pictureDeveloper={6}, gameDescription={7}, minimunRequirements={8}, recommendedRequirements={9}, originalPrice={10}, discountedPrice={11}, releaseDate={12}, pictureGameplay={13}")
        @CsvSource({
                        "1, 85, 'The Legend of Zelda', 'Nintendo', 'Nintendo', '/img/frontpage/zelda.png', '/img/developer/nintendo.png', 'An epic action-adventure game.', '2GB RAM, Intel HD 4000', '4GB RAM, GTX 960', 59.99, 39.99, 2017-03-03, '/img/gameplay/TheLegendOfZelda'",
                        "2, 90, 'God of War', 'Santa Monica Studio', 'Sony', '/img/frontpage/godofwar.png', '/img/developer/sony.png', 'A powerful narrative-driven action game.', '4GB RAM, GTX 750', '8GB RAM, RTX 2060', 49.99, 29.99, 2018-04-20, '/img/gameplay/GodOfWar'",
                        "3, 88, 'Cyberpunk 2077', 'CD Projekt Red', 'CD Projekt', '/img/frontpage/cyberpunk.png', '/img/developer/cdprojekt.png', 'A futuristic open-world RPG.', '8GB RAM, GTX 970', '16GB RAM, RTX 3070', 69.99, 59.99, 2020-12-10, '/img/gameplay/Ciberbug"
        })
        @DisplayName("Comprobation Constructor Product()")

        void testConstructorProduct(int id, int gameScore, String name, String gameDeveloper, String gameDistributor,
                        String pictureGame, String pictureDeveloper, String gameDescription, String minimunRequirements,
                        String recommendedRequirements, double originalPrice, double discountedPrice,
                        LocalDate releaseDate, String pictureGameplay) {

                Product product = new Product(id, gameScore, name, gameDeveloper, gameDistributor, pictureGame,
                                pictureDeveloper, gameDescription, minimunRequirements, recommendedRequirements,
                                originalPrice, discountedPrice, releaseDate, pictureGameplay);

                assertAll(
                                () -> assertEquals(id, product.getId()),
                                () -> assertEquals(gameScore, product.getGameScore()),
                                () -> assertEquals(name, product.getName()),
                                () -> assertEquals(gameDeveloper, product.getGameDeveloper()),
                                () -> assertEquals(gameDistributor, product.getGameDistributor()),
                                () -> assertEquals(pictureGame, product.getPictureGame()),
                                () -> assertEquals(pictureDeveloper, product.getPictureDeveloper()),
                                () -> assertEquals(gameDescription, product.getGameDescription()),
                                () -> assertEquals(minimunRequirements, product.getMinimunRequirements()),
                                () -> assertEquals(recommendedRequirements, product.getRecommendedRequirements()),
                                () -> assertEquals(originalPrice, product.getOriginalPrice()),
                                () -> assertEquals(discountedPrice, product.getDiscountedPrice()),
                                () -> assertEquals(releaseDate, product.getReleaseDate()),
                                () -> assertEquals(pictureGameplay, product.getPictureGameplay()));
        }

        @ParameterizedTest
        @CsvSource({
                        "80, 80, 90, 0", // Caso si precio con decuento es mayor que el precio original deberia devolver
                                         // 0
                        "-10, 0, -5, 0", // Caso con valores negativos deberia devolver 0
                        "80, 80, 60, 60" // Caso normal
        })
        @DisplayName("Test valid prices for Original and Discounted")
        void testConstructorValores(int precioOriginal, int precioOriginalResult, int precioDiscounted,
                        int precioDiscountedResult) {
                baseProduct.setOriginalPrice(precioOriginal);
                baseProduct.setDiscountedPrice(precioDiscountedResult);

                assertAll(
                                () -> assertEquals(baseProduct.getOriginalPrice(), precioOriginalResult),
                                () -> assertEquals(baseProduct.getDiscountedPrice(), precioDiscountedResult));
        }
}
