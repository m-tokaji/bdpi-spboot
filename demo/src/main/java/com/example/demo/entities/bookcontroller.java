package com.example.demo.entities;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.Valid;



@Controller

@RequestMapping(path = "/books")
public class bookcontroller {

    @Autowired
    private bookrepo BookRepo;
    @Autowired
    private genresrepo genreRepo;

    @GetMapping(path = "/show_books")
    public String  showBooks(Model model) {

        model.addAttribute("books",BookRepo.findAll() );
        return "show-books";
    }

    @GetMapping("/show_books/showBookAddForm")
    public String showBAddForm(Model model) {
        Books book= new Books();
        model.addAttribute("book", book);
        model.addAttribute("genres",genreRepo.findAll());
        return "add-book";
    }
    
    @PostMapping("/show_books/showBookAddForm")
    public String addBook( @Valid @ModelAttribute("book") Books book, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("genres",genreRepo.findAll());
            return "add-book";
        }
         
        Set<Relation> relations = new HashSet<>();
    for (Long genreId : book.getSelids()) {
        Genres g = genreRepo.findById(genreId).orElseThrow();
        Relation r = new Relation();
        r.setBook(book);
        r.setGenre(g);
        relations.add(r);
    }
        book.setGenres(relations);
        BookRepo.save(book);
        return "redirect:/books/show_books";
    }

    @GetMapping("/edit/{idcarte}")
    public String ShowEditBook(@PathVariable("idcarte") Long id, Model m)
    {

        Books b=BookRepo.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Invalid book id: " + id));
        
        m.addAttribute("book", b);
        m.addAttribute("genres",genreRepo.findAll());
        return "edit-book";
    }

    @PostMapping("/edit/{idcarte}")
    public String editBook(@PathVariable("idcarte") Long id, @Valid Books book, 
    BindingResult result ) {
    if (result.hasErrors()) {
        book.setId(id);
        return "edit-book";
    }

    Set<Relation> relations = new HashSet<>();
    for (Long genreId : book.getSelids()) {
        Genres g = genreRepo.findById(genreId).orElseThrow();
        Relation r = new Relation();
        r.setBook(book);
        r.setGenre(g);
        relations.add(r);
    }
    book.setGenres(relations);
        
    BookRepo.save(book);
    BookRepo.deleteById(id);
    book.setId(id);
    return "redirect:/books/show_books";
    }

    @GetMapping("/delete/{idcarte}")
    public String deleteBook(@PathVariable("idcarte") Long id) {
        Books b= BookRepo.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Invalid book Id:" + id));
        BookRepo.delete(b);
        return "redirect:/books/show_books";
    }


        

}
