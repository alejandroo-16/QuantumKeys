package com.fpmislata.daw1.quantumkeys.unit.persistance.repository.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.persistance.dao.ProductDao;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.ProductRepositoryImpl;

@ExtendWith(MockitoExtension.class)
public class ProductRepositoryImplTest {

    @Mock
    private ProductDao productDao;

    @InjectMocks
    private ProductRepositoryImpl productRepositoryImpl;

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
                    "PC, PlayStation, Xbox",
                    "Intel Core i5-2500K, 12GB RAM, NVIDIA GeForce GTX 770",
                    "Intel Core i7-4770K, 16GB RAM, NVIDIA GeForce GTX 1060",
                    59.99,
                    29.99,
                    LocalDate.of(2018, 10, 26)),
            new Product(3,
                    92,
                    "Hollow Knight",
                    "Team Cherry",
                    "Team Cherry",
                    "hollowknight.jpg",
                    "teamcherry.jpg",
                    "Explora un vasto reino subterráneo lleno de desafíos en este aclamado juego de plataformas y acción.",
                    "PC, PlayStation, Nintendo Switch",
                    "Intel Core 2 Duo E5200, 4GB RAM, NVIDIA GeForce 9800GT",
                    "Intel Core i3-2100, 8GB RAM, NVIDIA GeForce GTX 560",
                    14.99,
                    9.99,
                    LocalDate.of(2017, 2, 24)),
            new Product(1,
                    89,
                    "The Witcher 3: Wild Hunt",
                    "CD Projekt RED",
                    "CD Projekt",
                    "witcher3.jpg",
                    "cdprojekt.jpg",
                    "Un épico RPG de mundo abierto donde juegas como Geralt de Rivia, un cazador de monstruos en un mundo lleno de peligros.",
                    "PC, PlayStation, Xbox",
                    "Intel Core i5-2500K, 8GB RAM, NVIDIA GeForce GTX 660",
                    "Intel Core i7-3770, 16GB RAM, NVIDIA GeForce GTX 770",
                    39.99,
                    19.99,
                    LocalDate.of(2015, 5, 19)));

    @Nested
    class findById {
        @Test
        void givenExistentId_shouldReturnProduct() {
            when(productDao.findById(1)).thenReturn(productsList.getFirst());
            Product productResult = productRepositoryImpl.findById(1);
            assertEquals(productsList.getFirst(), productResult);
        }

        @Test
        void givenNonExistentId_shouldReturnNull() {
            when(productDao.findById(1)).thenReturn(null);
            Product productResult = productRepositoryImpl.findById(1);
            assertNull(productResult);
        }
    }

    @Nested
    class findByGenre {
        @Test
        void givenExistentGenre_shouldReturnProducts() {
            when(productDao.findByGenre("survival")).thenReturn(productsList);
            List<Product> productsResult = productRepositoryImpl.findByGenre("survival");
            assertEquals(productsList, productsResult);
        }

        @Test
        void givenNonExistentGenre_shouldReturnNull() {
            when(productDao.findByGenre("survival")).thenReturn(productsList);
            List<Product> productsResult = productRepositoryImpl.findByGenre("survival");
            assertNull(productsResult);
        }
    }

    @Nested
    class findAllProducts {
        @Test
        void givenAllProducts_shouldReturnAll() {
            when(productDao.findAllProducts()).thenReturn(productsList);
            List<Product> productsResult = productRepositoryImpl.findAllProducts();
            assertEquals(productsList, productsResult);
        }
    }
}
