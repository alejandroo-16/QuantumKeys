package com.fpmislata.daw1.quantumkeys.unit.persistance.repository.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;
import com.fpmislata.daw1.quantumkeys.persistance.dao.PlatformDAO;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.PlatformRepositoryImpl;

@ExtendWith(MockitoExtension.class)
public class PlatformRepositoryImplTest {
    @Mock
    private PlatformDAO platformDAO;

    @InjectMocks
    private PlatformRepositoryImpl platformRepositoryImpl;

    private final List<Platform> platformList = List.of(
            new Platform(1, "PC"),
            new Platform(2, "PlayStation"),
            new Platform(3, "Xbox"),
            new Platform(4, "Nintendo"));

    @Nested
    class findById {
        @Test
        void givenExistentId_shouldReturnPlatform() {
            when(platformDAO.findById(1)).thenReturn(platformList.getFirst());
            Platform platformResult = platformRepositoryImpl.findById(1);
            assertEquals(platformList.getFirst(), platformResult);
        }

        @Test
        void givenNonExistentId_shouldReturnNull() {
            when(platformDAO.findById(1)).thenReturn(null);
            Platform platformResult = platformRepositoryImpl.findById(1);
            assertNull(platformResult);
        }
    }

    @Nested
    class findByProduct {
        @Test
        void givenExistentGenre_shouldReturnProducts() {
            when(platformDAO.findByProduct(1)).thenReturn(platformList);
            List<Platform> productsResult = platformRepositoryImpl.findByProduct(1);
            assertEquals(platformList, productsResult);
        }

        @Test
        void givenNonExistentGenre_shouldReturnNull() {
            when(platformDAO.findByProduct(1)).thenReturn(null);
            List<Platform> productsResult = platformRepositoryImpl.findByProduct(1);
            assertNull(productsResult);
        }
    }

    
}
