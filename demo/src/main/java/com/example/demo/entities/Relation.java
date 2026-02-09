package com.example.demo.entities;

import jakarta.persistence.*;

@Entity
public class Relation {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="book_id")
    private Books book;

    @ManyToOne
    @JoinColumn(name="genre_id")
    private Genres genre;

    public void setBook(Books b)
    {
        this.book=b;
    }

    public void setGenre(Genres b)
    {
        this.genre=b;
    }

    public Books getBook()
    {
        return book;
    }

    public Genres getGenre()
    {
        return genre;
    }


    


}
