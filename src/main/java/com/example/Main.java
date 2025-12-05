package com.example;

import com.example.collection.controller.GenreController;
import com.example.collection.dao.GenreDAO;
import com.example.collection.view.Console;

public class Main {
    public static void main(String[] args) {
        GenreDAO dao = new GenreDAO();
        Console view = new Console();
        new GenreController(dao, view).run();
    }
}
