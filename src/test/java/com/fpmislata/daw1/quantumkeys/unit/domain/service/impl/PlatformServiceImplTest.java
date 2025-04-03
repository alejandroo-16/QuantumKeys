package com.fpmislata.daw1.quantumkeys.unit.domain.service.impl;

import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.PlatformServiceImpl;
import com.fpmislata.daw1.quantumkeys.persistance.repository.PlatformRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PlatformServiceImplTest {

    private static final List<Platform> platformList = List.of(
            new Platform(1, "PlayStation"),
            new Platform(2, "Xbox"),
            new Platform(3, "Nintendo"),
            new Platform(4, "Ordenador"));

    @Mock
    private PlatformRepository platformRepository;
    @InjectMocks
    private PlatformServiceImpl platformService;

    @Nested
    class FindById {
        @Test
        @DisplayName("Si le damos un id que no tenemos registrado devuelve null")
        void findById_givenIdNotFound_shouldReturnNull() {
            //Arrange
            int idMuyAlto = 99;
            when(platformRepository.findById(idMuyAlto)).thenReturn(null);
            //Act
            Platform result = platformService.findById(idMuyAlto);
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

            when(platformRepository.findById(id)).thenReturn(expectedPlatform);

            //Act
            Platform result = platformService.findById(id);

            //Assert
            assertSame(expectedPlatform, result);
        }

        @Test
        void findById_givenDifferentId_shouldReturnDifferentPlatform() {
            //Assert
            Platform expectedPlatform = platformList.get(2); //Coge el tercer elemento de la lista que hemos creado fuera
            int id = expectedPlatform.getId();

            when(platformRepository.findById(id)).thenReturn(expectedPlatform);

            //Act
            Platform result = platformService.findById(id);

            //Assert
            assertSame(expectedPlatform, result);
        }
    }
}