package com.example.demo.entities;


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
@RequestMapping(path = "/genres")
public class genrecontroller {

    @Autowired
    private genresrepo genreRepo;

    @GetMapping(path = "/show_genres")
    public String  showBooks(Model model) {

        model.addAttribute("genres",genreRepo.findAll() );
        return "show-genres";
    }

    @GetMapping("/showGenreAddForm")
    public String showGAddForm(Model model) {
        Genres gen= new Genres();
        model.addAttribute("genre", gen);
        return "add-genre";
    }
    
    @PostMapping("/addGenre")
    public String addBook(@Valid @ModelAttribute("genre") Genres genre, BindingResult result) {
        if (result.hasErrors()) {
            return "add-genre";
        }
        
        genreRepo.save(genre);
        return "redirect:/genres/show_genres";
    }

    @GetMapping("/delete/{genreid}")
    public String deletegen(@PathVariable("genreid") Long id) {
        Genres g= genreRepo.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Invalid genre Id:" + id));
        genreRepo.delete(g);
        return "redirect:/genres/show_genres";
    }
    

}
