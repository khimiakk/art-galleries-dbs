package org.example.artgalleries.report;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {

    private final ReportRepository reportRepository;

    public ReportController(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    @GetMapping("/reports/artists")
    public String artistDirectory(Model model) {
        model.addAttribute("rows", reportRepository.getArtistDirectory());
        return "report/artists";
    }

    @GetMapping("/reports/exhibitions")
    public String exhibitionSchedule(Model model) {
        model.addAttribute("rows", reportRepository.getExhibitionSchedule());
        return "report/exhibitions";
    }

    @GetMapping("/reports/artist-styles")
    public String artistStyles(Model model) {
        model.addAttribute("rows", reportRepository.getArtistStylesReport());
        return "report/artist-styles";
    }

    @GetMapping("/reports/curator-summary")
    public String curatorSummary(Model model) {
        model.addAttribute("rows", reportRepository.getCuratorSummary());
        return "report/curator-summary";
    }
}