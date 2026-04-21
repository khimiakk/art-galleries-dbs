package org.example.artgalleries.exhibition;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ExhibitionController {

    private final ExhibitionRepository exhibitionRepository;

    public ExhibitionController(ExhibitionRepository exhibitionRepository) {
        this.exhibitionRepository = exhibitionRepository;
    }

    @GetMapping("/exhibition")
    public String list(Model model) {
        model.addAttribute("exhibitions", exhibitionRepository.findAll());
        return "exhibition/list";
    }

    @GetMapping("/exhibition/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        model.addAttribute("exhibition", exhibitionRepository.findById(id));
        return "exhibition/edit";
    }

    @PostMapping("/exhibition/edit")
    public String edit(Exhibition exhibition) {
        exhibitionRepository.update(exhibition);
        return "redirect:/exhibition";
    }

    @GetMapping("/exhibition/create")
    public String createForm(Model model) {
        model.addAttribute("exhibition", new Exhibition());
        return "exhibition/create";
    }

    @PostMapping("/exhibition/create")
    public String create(Exhibition exhibition) {
        exhibitionRepository.save(exhibition);
        return "redirect:/exhibition";
    }

    @PostMapping("/exhibition/delete")
    public String delete(@RequestParam Integer exhibitionID) {
        exhibitionRepository.deleteById(exhibitionID);
        return "redirect:/exhibition";
    }
}