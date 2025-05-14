package com.fpmislata.daw1.quantumkeys.unit.domain.service.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.ProductServiceImpl;
import com.fpmislata.daw1.quantumkeys.persistance.repository.GenreRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.PlatformRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.ProductRepository;

@ExtendWith(MockitoExtension.class)
public class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private GenreRepository genreRepository;

    @Mock
    private PlatformRepository platformRepository;

    @InjectMocks
    private ProductServiceImpl productServiceImpl;

    private final List<Product> productsList = List.of(
            new Product(
                    2,
                    94,
                    "Red Dead Redemption 2",
                    "Rockstar Games",
                    "Rockstar Games",
                    "rdr2.jpg",
                    "rockstar.jpg",
                    "Sumérgete en la vida de un forajido en el Viejo Oeste en esta epopeya que combina acción y aventura.",
                    "Intel Core i5-2500K, 12GB RAM, NVIDIA GeForce GTX 770",
                    "Intel Core i7-4770K, 16GB RAM, NVIDIA GeForce GTX 1060",
                    59.99,
                    29.99,
                    LocalDate.of(2018, 10, 26),
                    "rockstar.jpg"),
            new Product(
                    3,
                    92,
                    "Hollow Knight",
                    "Team Cherry",
                    "Team Cherry",
                    "hollowknight.jpg",
                    "teamcherry.jpg",
                    "Explora un vasto reino subterráneo lleno de desafíos en este aclamado juego de plataformas y acción.",
                    "Intel Core 2 Duo E5200, 4GB RAM, NVIDIA GeForce 9800GT",
                    "Intel Core i3-2100, 8GB RAM, NVIDIA GeForce GTX 560",
                    14.99,
                    9.99,
                    LocalDate.of(2017, 2, 24),
                    "hollowknight.jpg"),
            new Product(
                    1,
                    89,
                    "The Witcher 3: Wild Hunt",
                    "CD Projekt RED",
                    "CD Projekt",
                    "witcher3.jpg",
                    "cdprojekt.jpg",
                    "Un épico RPG de mundo abierto donde juegas como Geralt de Rivia, un cazador de monstruos en un mundo lleno de peligros.",
                    "Intel Core i5-2500K, 8GB RAM, NVIDIA GeForce GTX 660",
                    "Intel Core i7-3770, 16GB RAM, NVIDIA GeForce GTX 770",
                    39.99,
                    19.99,
                    LocalDate.of(2015, 5, 19),
                    "witcher3.jpg"));

    private final List<Genre> genresList = List.of(
            new Genre(1, "Action"),
            new Genre(2, "Adventure"),
            new Genre(3, "Role-Playing"));

    @Nested
    class testFindById {
        @Test
        void givenExistentId_shouldReturnProduct() {
            when(productRepository.findById(1)).thenReturn(productsList.getFirst());
            Product productResult = productServiceImpl.findById(1);
            assertEquals(productsList.getFirst(), productResult);
        }

        @Test
        void givenNonExistentId_shouldReturnNull() {
            when(productRepository.findById(1)).thenReturn(null);
            Product productResult = productServiceImpl.findById(1);
            assertNull(productResult);
        }

        @Test
        void GivenExistentId_shouldReturnGenres() {
            when(genreRepository.findByProduct(1)).thenReturn(genresList);
            when(productRepository.findById(1)).thenReturn(productsList.getFirst());
            Product productResult = productServiceImpl.findById(1);

            assertAll(
                    () -> assertEquals(productsList.getFirst(), productResult),
                    () -> assertEquals(genresList, productResult.getGenres()));
        }

        @Nested
        class testFindByGenre {
            @Test
            void givenExistentGenre_shouldReturnProducts() {
                when(productRepository.findByGenre("survival")).thenReturn(productsList);
                List<Product> productsResult = productServiceImpl.findByGenre("survival");
                assertEquals(productsList, productsResult);
            }

            @Test
            void givenNonExistentGenre_shouldReturnNull() {
                when(productRepository.findByGenre("survival")).thenReturn(List.of());
                List<Product> productsResult = productServiceImpl.findByGenre("survival");
                assertTrue(productsResult.isEmpty());
            }
        }

        @Nested
        class testFindAllProducts {
            @Test
            void givenAllProducts_shouldReturnAll() {
                when(productRepository.findAllProducts()).thenReturn(productsList);
                List<Product> productsResultado = productServiceImpl.findAllProducts();
                assertEquals(productsList, productsResultado);
            }
        }

        @Nested
        class testFindByPlatform {
            @Test
            void givenExistentPlatform_shouldReturnProducts() {
                when(productRepository.findByPlatform("pc")).thenReturn(productsList);
                List<Product> productsResult = productServiceImpl.findByPlatform("pc");

                assertEquals(productsList, productsResult);
            }

            @Test
            void givenNonExistentPlatform_shouldReturnNull() {
                when(productRepository.findByPlatform("pc")).thenReturn(List.of());
                List<Product> productResult = productServiceImpl.findByPlatform("pc");

                assertTrue(productResult.isEmpty());
            }
        }

        @Nested
        class FindBySearchTests {
            @Test
            void findBySearch_GivenValidName_ShouldReturnProducts() {
                when(productRepository.findBySearch("red dead")).thenReturn(productsList);
                List<Product> products = productServiceImpl.findBySearch("red dead");

                assertEquals(products, productsList);
            }

            @Test
            void findBySearch_GivenNonValidName_ShouldReturnProducts() {
                when(productRepository.findBySearch("nonExistentWord")).thenReturn(List.of());
                List<Product> products = productServiceImpl.findBySearch("nonExistentWord");

                assertNull(products);
            }
        }
    }
}
