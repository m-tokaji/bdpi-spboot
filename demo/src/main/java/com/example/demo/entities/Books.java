package com.example.demo.entities;


import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Books {


    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Book name field is mandatory")
    private String bookName;

    private String author;

    
    private Integer releaseDate;

    @OneToMany(mappedBy = "book", cascade =
CascadeType.ALL, orphanRemoval = true)
    private Set<Relation> genres= new HashSet<>();

    private Set<Long> selids;

    public void setSelids(Set<Long> gn)
    {
        this.selids=gn;
    }

    public Set<Long> getSelids()
    {
        return selids;
    }

    public void setGenres(Set<Relation> gn)
    {
        this.genres=gn;
    }

    public Set<Relation> getGenres()
    {
        return genres;
    }

    public String getBookName()
    {
        return bookName;
    }

    public String getAuthor()
    {
        return author;
    }

    public Long getId()
    {
        return id;
    }

    public Integer getReleaseDate()
    {
        return releaseDate;
    }

    public void setBookName(String n)
    {
        this.bookName=n;
    }

    public void setAuthor(String n)
    {
        this.author=n;
    }

    public void setReleaseDate(Integer n)
    {
        this.releaseDate=n;
    }
    
    public void setId(Long n)
    {
        this.id=n;
    }
   





}
