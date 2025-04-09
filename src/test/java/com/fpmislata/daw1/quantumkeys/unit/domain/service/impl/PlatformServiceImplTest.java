package com.fpmislata.daw1.quantumkeys.unit.domain.service.impl;

import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.PlatformServiceImpl;
import com.fpmislata.daw1.quantumkeys.persistance.repository.PlatformRepository;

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
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PlatformServiceImplTest {

    private static final List<Platform> platformList = List.of(
            new Platform(1, "PlayStation","null"),
            new Platform(2, "Xbox","null"),
            new Platform(3, "Nintendo","null"),
            new Platform(4, "Ordenador","null"));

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
    private PlatformRepository platformRepository;
    @InjectMocks
    private PlatformServiceImpl platformService;

    @Nested
    class FindById {
        @Test
        @DisplayName("Si le damos un id que no tenemos registrado devuelve null")
        void findById_givenIdNotFound_shouldReturnNull() {
            int idMuyAlto = 99;
            when(platformRepository.findById(idMuyAlto)).thenReturn(null);

            Platform result = platformService.findById(idMuyAlto);

            assertNull(result);
        }


        @Test
        @DisplayName("Si le damos un id registrado concreto nos devuelve el producto")
        void findById_givenId_shouldReturnPlatform() {
            Platform expectedPlatform = new Platform(2, "TestPlatform","null"); // Usando un objeto creado dentro del test
            int id = expectedPlatform.getId();

            when(platformRepository.findById(id)).thenReturn(expectedPlatform);

            Platform result = platformService.findById(id);

            assertSame(expectedPlatform, result);
        }

        @Test
        void findById_givenDifferentId_shouldReturnDifferentPlatform() {
            Platform expectedPlatform = platformList.get(2); //Coge el tercer elemento de la lista que hemos creado fuera
            int id = expectedPlatform.getId();

            when(platformRepository.findById(id)).thenReturn(expectedPlatform);

            Platform result = platformService.findById(id);

            assertSame(expectedPlatform, result);
        }
    }

    @Nested
    class FindByIdProduct { //Te devuelve las plataformas que tienen ese id de producto asociado

        @Test
        void givenIdAssociatedWithNothing_shouldReturnNull() {
            when(platformRepository.findByIdProduct(productTest.getId())).thenReturn(null); // cuando mi objeto platformRepository tiene un id de producto

            List<Platform> platforms = platformService.findByIdProduct(productTest.getId()); //

            assertNull(platforms);

        }

        @Test
        void givenIdAssociatedProduct_shouldReturnListWithPlatforms() {
            when(platformRepository.findByIdProduct(productTest.getId())).thenReturn(platformList); // En este caso, le digo que la plataformaRepositorio con un id de producto X (5 por ejemplo) me va a devolver una lista que supuestamente contiene todas las plataformas donde esta ese id.
            //Al final lo importante es que devuelva una lista, no nos importa mucho su contenido mientras el contenido de uno y otro sea igual

            List<Platform> platforms = platformService.findByIdProduct(productTest.getId()); // Aqui sale una lista con todos las plataformasService que tienen asociado

            assertEquals(platformList, platforms);
        }

        @Test
        void givenOtherIdAssociatedProduct_shouldReturnListWithPlatforms() {

            when(platformRepository.findByIdProduct(2)).thenReturn(platformList);

            List<Platform> platforms = platformService.findByIdProduct(2);

            assertEquals(platformList, platforms);
        }

    }
    @Nested
    class FindByPlatform {
        @Test
        void giveNonExistentPlatform_shouldReturnNull() {

            when(platformRepository.findByPlatform("bakugan")).thenReturn(null);

            Platform platform = platformService.findByPlatform("bakugan");

            assertNull(platform);
        }

        @Test
        void givenExistingPlatform_shouldReturnPlatform() {
            Platform expectedPlatform = new Platform(10, "SteamDeck","null");
            when(platformRepository.findByPlatform("steamdeck")).thenReturn(expectedPlatform);

            Platform result = platformService.findByPlatform("SteamDeck");

            assertEquals(expectedPlatform, result);
        }

        @Test
        void givenNullPlatform_shouldReturnNull() {

            when(platformRepository.findByPlatform("null")).thenReturn(null);

            Platform result = platformService.findByPlatform("null");

            assertNull(result);
        }

    }
    @Nested
    class FindAllPlatforms {
        @Test
        void givenAllProducts_shouldReturnAll() {
            when(platformRepository.findAllPlatforms()).thenReturn(platformList);
            List<Platform> allPlatforms = platformService.findAllPlatforms();
            assertEquals(platformList, allPlatforms);
        }

        @Test
        void givenNoPlatforms_shouldReturnEmptyList() {
            when(platformRepository.findAllPlatforms()).thenReturn(List.of());

            List<Platform> result = platformService.findAllPlatforms();

            assertTrue(result.isEmpty());
        }
    }

}