package com.example.demo.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.*;


@Entity
public class Genres {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @NotBlank(message = "Genre name field must be filled")
    private String GenreName;

    @OneToMany(mappedBy = "genre", cascade =
CascadeType.ALL, orphanRemoval = true)
    private Set<Relation> books=new HashSet<>();

    public String getGenreName()
    {
        return GenreName;
    }

    public Set<Relation> getBooks()
    {
        return books;
    }

    public void setBooks(Set<Relation> s)
    {
        this.books=s;
    }
    
    public Long getId()
    {
        return id;
    }

    public void setGenreName(String n)
    {
        this.GenreName=n;
    }

    public void setId(Long n)
    {
        this.id=n;
    }


}
