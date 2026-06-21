package com.ticket.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.Table;

import jakarta.persistence.Id;

import jakarta.persistence.GeneratedValue;

import jakarta.persistence.GenerationType;

@Entity

@Table(name = "movies")

public class Movie {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String title;

    private String genre;

    private String duration;

    public Movie() {

    }

    public Movie(Long id, String title, String genre, String duration) {
this.id = id;

        this.title = title;

        this.genre = genre;

        this.duration = duration;

    }

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }

    public void setTitle(String title) { this.title = title; }

    public String getGenre() { return genre; }

    public void setGenre(String genre) { this.genre = genre; }

    public String getDuration() { return duration; }

    public void setDuration(String duration) { this.duration = duration; }

}
 