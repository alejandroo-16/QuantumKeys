package com.fpmislata.daw1.quantumkeys.unit.persistance.repository.impl;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.persistance.dao.GenreDao;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.GenreRepositoryImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class GenreRepositoryImplTest {
    @Mock
    private GenreDao genreDao;

    @InjectMocks
    private GenreRepositoryImpl genreRepositoryImpl;

    private static final List<Genre> genreList = List.of(
            new Genre(1,"Adventure"),
            new Genre(2,"RPG"),
            new Genre(3,"Survival"),
            new Genre(4,"Action"));

    @Nested
    class TestFindById {
        @Test
        @DisplayName("Given a correct genre should return genre ")
        void givenExistenId_ShouldReturnGenre() {
            when(genreDao.findById(1)).thenReturn(genreList.getFirst());
            Genre genreResult = genreRepositoryImpl.findById(1);

            assertEquals(genreList.getFirst(), genreResult);

        }

        @Test
        @DisplayName("Given a not existent genre should return null ")
        void givenNotExistenId_ShouldReturnNull() {
            when(genreDao.findById(1)).thenReturn(null);
            Genre genreResult = genreRepositoryImpl.findById(1);
            assertNull(genreResult);
        }
    }

    @Nested
    class TestFindAll{
        @Test
        @DisplayName("Should return all genres")
            void ShouldReturnAllGenres(){
            when(genreDao.findAll()).thenReturn(genreList);
            List<Genre> genreResults = genreRepositoryImpl.findAll();
            assertEquals(genreList,genreResults);
        }

    }

    @Nested
    class TestFindByProduct{
         @Test
         @DisplayName("GivenExistingProduct_ShouldReturnGenres")
        void givenExistingProduct_ShouldReturnGenres(){
            Product product = new Product();
            when(genreDao.findByProduct(product.getId())).thenReturn(genreList);
            List<Genre> genreResult = genreRepositoryImpl.findByProduct(product.getId());
            assertEquals(genreList,genreResult);
         }
        @Test
        @DisplayName("GivenNonExistingProduct_ShouldReturnGenres")
        void givenNonExistingProduct_ShouldReturnGenres(){
            Product product = new Product();
            when(genreDao.findByProduct(product.getId())).thenReturn(null);
            List<Genre> genreResult = genreRepositoryImpl.findByProduct(product.getId());
            assertNull(genreResult);

        }
    }

        @Nested
        class TestFindByGenre{
            @Test
            @DisplayName("GivenNonExistingGenre_ShouldReturnGenre")
            void givenNonExistingGenre_ShouldReturnGenres(){
                when(genreDao.findByGenre("Survival")).thenReturn(genreList.get(2));
                Genre genreResult = genreRepositoryImpl.findByGenre("Survival");
                assertEquals("Survival", genreResult.getName());
            }

            @Test
            @DisplayName("GivenNonExistingGenre_ShouldReturnGenre")
            void givenNonExistingGenre_ShouldReturnNullGenres(){
                when(genreDao.findByGenre("Survival")).thenReturn(null);
                Genre genreResult = genreRepositoryImpl.findByGenre("Survival");
                assertNull(genreResult);
            }
        }

    }

