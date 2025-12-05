package com.example.collection.model;

public class modelledGenre {
    private Integer genreId;
    private String name;
    private String description;

    public modelledGenre() {}

    public modelledGenre(Integer id, String name, String description) {
        this.genreId = id;
        this.name = name;
        this.description = description;
    }

    public modelledGenre(String name, String description) {
        this(null, name, description);
    }

    public Integer getGenreId() {
        return genreId;
    }

    public void setGenreId(Integer genreId) {
        this.genreId = genreId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Genre{" +
                "genreId=" + genreId +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
