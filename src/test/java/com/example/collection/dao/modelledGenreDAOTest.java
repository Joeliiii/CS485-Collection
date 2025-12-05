package com.example.collection.dao;

import com.example.collection.model.modelledGenre;
import org.junit.jupiter.api.*;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class modelledGenreDAOTest {

    private static GenreDAO dao;

    @BeforeAll
    static void setup() {
        dao = new GenreDAO();
    }

    @BeforeEach
    void clean() throws SQLException {
        dao.deleteAll();
    }

    @Test
    @Order(1)
    void testCreateAndFindById() throws SQLException {
        modelledGenre g = dao.create(new modelledGenre("Puzzle", "Logic games"));
        assertNotNull(g.getGenreId());

        Optional<modelledGenre> found = dao.findById(g.getGenreId());
        assertTrue(found.isPresent());
        assertEquals("Puzzle", found.get().getName());
    }

    @Test
    @Order(2)
    void testFindAll() throws SQLException {
        dao.create(new modelledGenre("RPG", "Role-playing"));
        dao.create(new modelledGenre("Shooter", "Bang bang"));

        List<modelledGenre> all = dao.findAll();
        assertEquals(2, all.size());
    }

    @Test
    @Order(3)
    void testUpdate() throws SQLException {
        modelledGenre g = dao.create(new modelledGenre("Action", "Fast games"));
        g.setName("Action+");
        g.setDescription("Fast + story");
        assertTrue(dao.update(g));
    }

    @Test
    @Order(4)
    void testDelete() throws SQLException {
        modelledGenre g = dao.create(new modelledGenre("Strategy", "Thinking"));
        assertTrue(dao.delete(g.getGenreId()));
    }
}
