package org.example.artgalleries.artist;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ArtistController {

    private final ArtistRepository artistRepository;

    public ArtistController(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    @GetMapping("/artist")
    public String list(Model model) {
        model.addAttribute("artists", artistRepository.findAll());
        return "artist/list";
    }

    @GetMapping("/artist/create")
    public String createForm(Model model) {
        model.addAttribute("artist", new Artist());
        return "artist/create";
    }

    @PostMapping("/artist/create")
    public String create(Artist artist) {
        artistRepository.save(artist);
        return "redirect:/artist";
    }

    @PostMapping("/artist/delete")
    public String delete(@RequestParam Integer artistID) {
        artistRepository.deleteById(artistID);
        return "redirect:/artist";
    }

    @GetMapping("/artist/edit")
    public String editForm(@RequestParam Integer id, Model model) {
        model.addAttribute("artist", artistRepository.findById(id));
        return "artist/edit";
    }

    @PostMapping("/artist/edit")
    public String update(Artist artist) {
        artistRepository.update(artist);
        return "redirect:/artist";
    }
}