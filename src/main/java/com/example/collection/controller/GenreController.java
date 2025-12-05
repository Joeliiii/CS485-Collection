package com.example.collection.controller;

import com.example.collection.dao.GenreDAO;
import com.example.collection.model.modelledGenre;
import com.example.collection.view.Console;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class GenreController {

    private final GenreDAO dao;
    private final Console view;

    public GenreController(GenreDAO dao, Console view) {
        this.dao = dao;
        this.view = view;
    }

    public void run() {
        boolean quit = false;

        while (!quit) {
            int choice = view.menu();
            try {
                switch (choice) {
                    case 1 -> create();
                    case 2 -> listAll();
                    case 3 -> findById();
                    case 4 -> update();
                    case 5 -> delete();
                    case 0 -> quit = true;
                    default -> view.println("Unknown choice.");
                }
            } catch (Exception e) {
                view.println("Error: " + e.getMessage());
            }
        }
    }

    private void create() throws SQLException {
        String name = view.readLine("Name: ");
        String desc = view.readLine("Description: ");
        modelledGenre g = dao.create(new modelledGenre(name, desc));
        view.println("Created: " + g);
    }

    private void listAll() throws SQLException {
        List<modelledGenre> all = dao.findAll();
        all.forEach(g -> view.println(g.toString()));
    }

    private void findById() throws SQLException {
        int id = view.readInt("Genre_ID: ");
        Optional<modelledGenre> g = dao.findById(id);
        view.println(g.map(Object::toString).orElse("Not found."));
    }

    private void update() throws SQLException {
        int id = view.readInt("Genre_ID to update: ");
        String name = view.readLine("New name: ");
        String desc = view.readLine("New description: ");
        boolean ok = dao.update(new modelledGenre(id, name, desc));
        view.println(ok ? "Updated." : "Update failed.");
    }

    private void delete() throws SQLException {
        int id = view.readInt("Genre_ID to delete: ");
        boolean ok = dao.delete(id);
        view.println(ok ? "Deleted." : "Delete failed.");
    }
}
