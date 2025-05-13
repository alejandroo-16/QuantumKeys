package com.fpmislata.daw1.quantumkeys.unit.persistance.dao.impl;

import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.PlatformDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PlatformDaoImplTest {
    static private Connection databaseConnection;
    static private PlatformDaoImpl platformDaoImpl;

    @BeforeAll
    static void setup() throws SQLException {
        databaseConnection = DataBaseConnection.getInstance().getConnection();
        DataBaseConnection.execute(databaseConnection, "sql/schema.sql");
        DataBaseConnection.execute(databaseConnection, "sql/data.sql");
        databaseConnection.setAutoCommit(false);
        platformDaoImpl = new PlatformDaoImpl();
    }

    @AfterEach
    void rollback() throws SQLException {
        databaseConnection.rollback();
    }

    @Nested
    class FindById {
        @Test
        void findById_WithExistentId_ShouldReturnPlatform() {
            Platform expected = platformDaoImpl.findAllPlatforms().getFirst();

            Platform actual = platformDaoImpl.findById(1);

                    assertEquals(expected, actual);
        }

        @Test
        void findById_WithNonExistentId_ShouldReturnNull() {
            Platform platform = platformDaoImpl.findById(0);

            assertNull(platform);
        }
    }

    @Nested
    class FindByPlatform {
        @Test
        void findByPlatform_WithExistentPlatform_ShouldReturnPlatforms() {
            Platform expected = platformDaoImpl.findById(1);
            Platform actual = platformDaoImpl.findByPlatform("pc"); // deberia devolver solo un juego


            assertEquals(expected, actual);
        }

        @Test
        void findByPlatform_WithNonExistentPlatform_ShouldReturnNull() {
            Platform platform = platformDaoImpl.findByPlatform("nonExistentPlatform");

            assertNull(platform);
        }
    }

    @Nested
    class FindAllPlatforms {
        @Test
        void findAllPlatforms_ShouldReturnAllSavedPlatforms() {
            List<Platform> platforms = platformDaoImpl.findAllPlatforms();

            assertTrue(platforms.size() == 4);
        }

        @Test
        void findAllPlatforms_WithNoPlatforms_ShouldReturnEmpty() throws SQLException {
            databaseConnection.prepareStatement("DELETE FROM product_platform;").execute();
            databaseConnection.prepareStatement("DELETE FROM platform;").execute();

            List<Platform> platforms = platformDaoImpl.findAllPlatforms();

            assertTrue(platforms.isEmpty());
        }

    }

    @Nested
    class FindByIdProduct {
        @Test
        void findByIdProduct_WithExistentIdProduct_ShouldReturnPlatforms() {

            List<Platform> expected = List.of(platformDaoImpl.findById(1), platformDaoImpl.findById(2));

            List<Platform> actual = platformDaoImpl.findByIdProduct(1);

            assertEquals(expected, actual);
        }

        @Test
        void findByIdProduct_WithNonExistentIdProduct_ShouldReturnEmptyList() {
            List<Platform> platforms = platformDaoImpl.findByIdProduct(999);

            assertTrue(platforms.isEmpty());
        }
    }
}
