package com.fpmislata.daw1.quantumkeys.unit.persistance.repository.impl;

import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.persistance.dao.PlatformDao;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.PlatformRepositoryImpl;
import org.junit.jupiter.api.DisplayName;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PlatformRepositoryImplTest {

    private static final List<Platform> platformList = List.of(
            new Platform(1, "PlayStation"),
            new Platform(2, "Xbox"),
            new Platform(3, "Nintendo"),
            new Platform(4, "Ordenador"));

    private final Product productTest = new Product(1,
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
            "rockstar.jpg");

    @Mock
    private PlatformDao platformDao;
    @InjectMocks
    private PlatformRepositoryImpl platformRepository;

    @Nested
    class FindById {
        @Test
        @DisplayName("Si le damos un id que no tenemos registrado devuelve null")
        void findById_givenIdNotFound_shouldReturnNull() {
            //Arrange
            int idMuyAlto = 99;
            when(platformDao.findById(idMuyAlto)).thenReturn(null);
            //Act
            Platform result = platformRepository.findById(idMuyAlto);
            //Assert
            assertNull(result);
            //assertEquals(null, result);
        }


        @Test
        @DisplayName("Si le damos un id registrado concreto nos devuelve el producto")
        void findById_givenId_shouldReturnPlatform() {
            // Arrange
            Platform expectedPlatform = new Platform(2, "TestPlatform"); // Usando un objeto creado dentro del test
            int id = expectedPlatform.getId();

            when(platformDao.findById(id)).thenReturn(expectedPlatform);

            //Act
            Platform result = platformRepository.findById(id);

            //Assert
            assertSame(expectedPlatform, result);
        }

        @Test
        void findById_givenDifferentId_shouldReturnDifferentPlatform() {
            //Assert
            Platform expectedPlatform = platformList.get(2); //Coge el tercer elemento de la lista que hemos creado fuera
            int id = expectedPlatform.getId();

            when(platformDao.findById(id)).thenReturn(expectedPlatform);

            //Act
            Platform result = platformRepository.findById(id);

            //Assert
            assertSame(expectedPlatform, result);
        }
    }
    @Nested
    class FindByIdProduct { //Te devuelve las plataformas que tienen ese id de producto asociado

        @Test
        void givenIdAssociatedWithNothing_shouldReturnNull() {
            // Arrange
            when(platformDao.findByIdProduct(productTest.getId())).thenReturn(null); // cuando mi objeto platformRepository tiene un id de producto

            // Act
            List<Platform> platforms = platformRepository.findByIdProduct(productTest.getId()); //

            // Assert:
            assertNull(platforms);
            //assertEquals(null, result);
        }

        @Test
        void givenIdAssociatedProduct_shouldReturnListWithPlatforms() {
            when(platformDao.findByIdProduct(productTest.getId())).thenReturn(platformList); // En este caso, le digo que la plataformaRepositorio con un id de producto X (5 por ejemplo) me va a devolver una lista que supuestamente contiene todas las plataformas donde esta ese id.
            //Al final lo importante es que devuelva una lista, no nos importa mucho su contenido mientras el contenido de uno y otro sea igual

            List<Platform> platforms = platformRepository.findByIdProduct(productTest.getId()); // Aqui sale una lista con todos las plataformasService que tienen asociado

            assertEquals(platformList, platforms);
        }

        @Test
        void givenOtherIdAssociatedProduct_shouldReturnListWithPlatforms() {
            //Arrange
            when(platformDao.findByIdProduct(2)).thenReturn(platformList);
            //Act
            List<Platform> platforms = platformRepository.findByIdProduct(2);
            //Assert
            assertEquals(platformList, platforms);
        }

    }
    @Nested
    class FindByPlatform {
        @Test
        void giveNonExistentPlatform_shouldReturnNull() {
            //Arrange
            when(platformDao.findByPlatform("Bakugan")).thenReturn(null);
            //Act
            Platform platform = platformRepository.findByPlatform("Ni idea");
            //Assert
            assertEquals(null,platform);
        }

        @Test
        void givenExistingPlatform_shouldReturnPlatform() {
            // Arrange
            Platform expectedPlatform = new Platform(10, "SteamDeck");
            when(platformDao.findByPlatform("SteamDeck")).thenReturn(expectedPlatform);

            // Act
            Platform result = platformRepository.findByPlatform("SteamDeck");

            // Assert
            assertEquals(expectedPlatform, result);
        }

        @Test
        void givenNullPlatform_shouldReturnNull() {
            // Arrange
            when(platformDao.findByPlatform(null)).thenReturn(null);

            // Act
            Platform result = platformRepository.findByPlatform(null);

            // Assert
            assertNull(result);
        }

    }
    @Nested
    class FindAllPlatforms {
        @Test
        void givenAllProducts_shouldReturnAll() {
            when(platformDao.findAllPlatforms()).thenReturn(platformList);
            List<Platform> allPlatforms = platformRepository.findAllPlatforms();
            assertEquals(platformList, allPlatforms);
        }

        @Test
        void givenNoPlatforms_shouldReturnEmptyList() {
            when(platformDao.findAllPlatforms()).thenReturn(List.of());

            List<Platform> result = platformRepository.findAllPlatforms();

            assertTrue(result.isEmpty());
        }
    }
}
