package com.srgec.movies_app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "movies")
public class Movies {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    @Column(length = 1000)
    private String description;
    @Column
    private String posterUrl;
    @Column
    private int publishedYear;
    @Column
    private String title;
    public Movies(int id, String description, String posterUrl, int publishedYear, String title) {
        this.id = id;
        this.description = description;
        this.posterUrl = posterUrl;
        this.publishedYear = publishedYear;
        this.title = title;
    }
}