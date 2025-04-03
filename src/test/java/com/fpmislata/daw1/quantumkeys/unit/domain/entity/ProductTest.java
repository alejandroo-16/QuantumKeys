package com.fpmislata.daw1.quantumkeys.unit.domain.entity;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.fpmislata.daw1.quantumkeys.domain.entity.Product;

public class ProductTest {
    /*
    @ParameterizedTest(name = "Product::constructor - id={0}, gameScore={1}, name={2}, gameDeveloper={3}, gameDistributor={4}, pictureGame={5}, pictureDeveloper={6}, gameDescription={7}, platformName={8}, minimunRequirements={9}, recommendedRequirements={10}, originalPrice={11}, discountedPrice={12}, releaseDate={13}")
    @CsvSource({
            "1, 85, 'The Legend of Zelda', 'Nintendo', 'Nintendo', '/img/zelda.png', '/img/nintendo.png', 'An epic action-adventure game.', 'Nintendo Switch', '2GB RAM, Intel HD 4000', '4GB RAM, GTX 960', 59.99, 39.99, 2017-03-03",
            "2, 90, 'God of War', 'Santa Monica Studio', 'Sony', '/img/godofwar.png', '/img/sony.png', 'A powerful narrative-driven action game.', 'PlayStation 4', '4GB RAM, GTX 750', '8GB RAM, RTX 2060', 49.99, 29.99, 2018-04-20",
            "3, 88, 'Cyberpunk 2077', 'CD Projekt Red', 'CD Projekt', '/img/cyberpunk.png', '/img/cdprojekt.png', 'A futuristic open-world RPG.', 'PC', '8GB RAM, GTX 970', '16GB RAM, RTX 3070', 69.99, 59.99, 2020-12-10"
    })
    void testConstructorProduct(int id, int gameScore, String name, String gameDeveloper, String gameDistributor,
            String pictureGame, String pictureDeveloper, String gameDescription, String platformName,
            String minimunRequirements, String recommendedRequirements, double originalPrice, double discountedPrice,
            LocalDate releaseDate) {

        Product product = new Product(id, gameScore, name, gameDeveloper, gameDistributor, pictureGame,
                pictureDeveloper, gameDescription, platformName, minimunRequirements, recommendedRequirements,
                originalPrice, discountedPrice, releaseDate);

        assertAll(
                () -> assertEquals(id, product.getId()),
                () -> assertEquals(gameScore, product.getGameScore()),
                () -> assertEquals(name, product.getName()),
                () -> assertEquals(gameDeveloper, product.getGameDeveloper()),
                () -> assertEquals(gameDistributor, product.getGameDistributor()),
                () -> assertEquals(pictureGame, product.getPictureGame()),
                () -> assertEquals(pictureDeveloper, product.getPictureDeveloper()),
                () -> assertEquals(gameDescription, product.getGameDescription()),
                () -> assertEquals(platformName, product.getPlatformName()),
                () -> assertEquals(minimunRequirements, product.getMinimunRequirements()),
                () -> assertEquals(recommendedRequirements, product.getRecommendedRequirements()),
                () -> assertEquals(originalPrice, product.getOriginalPrice()),
                () -> assertEquals(discountedPrice, product.getDiscountedPrice()),
                () -> assertEquals(releaseDate, product.getReleaseDate()));
    }
    */

}
