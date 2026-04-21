package org.example.artgalleries.artiststyle;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ArtistStyleController {

    private final ArtistStyleRepository artistStyleRepository;

    public ArtistStyleController(ArtistStyleRepository artistStyleRepository) {
        this.artistStyleRepository = artistStyleRepository;
    }

    @GetMapping("/artist-style")
    public String list(Model model) {
        model.addAttribute("artistStyles", artistStyleRepository.findAll());
        return "artiststyle/list";
    }

    @PostMapping("/artist-style/delete")
    public String delete(@RequestParam Integer artistID, @RequestParam String styleName) {
        artistStyleRepository.delete(artistID, styleName);
        return "redirect:/artist-style";
    }
}