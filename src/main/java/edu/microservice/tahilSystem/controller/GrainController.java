package edu.microservice.tahilSystem.controller;

import edu.microservice.tahilSystem.dto.GrainDTO;
import edu.microservice.tahilSystem.service.GrainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class GrainController {

    private final GrainService grainService;

    @Autowired
    public GrainController(GrainService grainService) {
        this.grainService = grainService;
    }

    // Kök dizine gelen istekleri /piyasalar'a yönlendir
    @GetMapping("/")
    public String root() {
        return "redirect:/piyasalar";
    }

    // Ana Sayfa artık /piyasalar
    @GetMapping("/piyasalar")
    public String getAllGrains(Model model) {
        model.addAttribute("grains", grainService.getAllGrains());
        return "grains";
    }

    // Detay Sayfası
    @GetMapping("/grain/{id}")
    public String getGrainDetail(@PathVariable Long id, Model model) {
        GrainDTO grain = grainService.getGrainById(id);
        if (grain != null) {
            model.addAttribute("grain", grain);
            return "grain-detail";
        }
        return "redirect:/piyasalar";
    }

    // Hakkımızda Sayfası
    @GetMapping("/about")
    public String about() {
        return "about";
    }

    // İletişim Sayfası
    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
}
