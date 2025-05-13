package com.fpmislata.daw1.quantumkeys.integration;

import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;
import com.fpmislata.daw1.quantumkeys.domain.service.PlatformService;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.PlatformServiceImpl;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.PlatformDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.PlatformRepositoryImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PlatformServiceImplIt {
    static private Connection dataBaseConnection;
    private PlatformService platformService = new PlatformServiceImpl(new PlatformRepositoryImpl(new PlatformDaoImpl()));

    @BeforeAll
    static void setup() throws SQLException {
        dataBaseConnection = DataBaseConnection.getInstance().getConnection();
        DataBaseConnection.execute(dataBaseConnection, "sql/schema.sql");
        DataBaseConnection.execute(dataBaseConnection, "sql/data.sql");
        dataBaseConnection.setAutoCommit(false);

    }

    @AfterEach
    void rollback() throws SQLException {
        dataBaseConnection.rollback();
    }

    @Nested
    class FindById {
        @Test
        void findById_WithExistentId_ShouldReturnPlatform() {
            Platform expected = platformService.findAllPlatforms().getFirst();

            Platform actual = platformService.findById(1);

            assertEquals(expected, actual);
        }

        @Test
        void findById_WithNonExistentId_ShouldReturnNull() {
            Platform platform = platformService.findById(0);

            assertNull(platform);
        }
    }

    @Nested
    class FindByPlatform {
        @Test
        void findByPlatform_WithExistentPlatform_ShouldReturnPlatforms() {
            Platform expected = platformService.findById(1);
            Platform actual = platformService.findByPlatform("pc"); // deberia devolver solo un juego


            assertEquals(expected, actual);
        }

        @Test
        void findByPlatform_WithNonExistentPlatform_ShouldReturnNull() {
            Platform platform = platformService.findByPlatform("nonExistentPlatform");

            assertNull(platform);
        }
    }

    @Nested
    class FindAllPlatforms {
        @Test
        void findAllPlatforms_ShouldReturnAllSavedPlatforms() {
            List<Platform> platforms = platformService.findAllPlatforms();

            assertTrue(platforms.size() == 4);
        }

        @Test
        void findAllPlatforms_WithNoPlatforms_ShouldReturnEmpty() throws SQLException {
            dataBaseConnection.prepareStatement("DELETE FROM product_platform;").execute();
            dataBaseConnection.prepareStatement("DELETE FROM platform;").execute();

            List<Platform> platforms = platformService.findAllPlatforms();

            assertTrue(platforms.isEmpty());
        }

    }

    @Nested
    class FindByIdProduct {
        @Test
        void findByIdProduct_WithExistentIdProduct_ShouldReturnPlatforms() {

            List<Platform> expected = List.of(platformService.findById(1), platformService.findById(2));

            List<Platform> actual = platformService.findByIdProduct(1);

            assertEquals(expected, actual);
        }

        @Test
        void findByIdProduct_WithNonExistentIdProduct_ShouldReturnEmptyList() {
            List<Platform> platforms = platformService.findByIdProduct(999);

            assertTrue(platforms.isEmpty());
        }
    }






}
