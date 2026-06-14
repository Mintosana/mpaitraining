package org.example.exam3.controller;

import org.example.exam3.dto.InchiriereDto;
import org.example.exam3.model.Inchiriere;
import org.example.exam3.service.InchiriereService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class InchiriereController {

    private final InchiriereService inchiriereService;

    public InchiriereController(InchiriereService inchiriereService) {
        this.inchiriereService = inchiriereService;
    }

    @GetMapping("/")
    public String redirectHome() {
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/utilizator")
    public String paginaUtilizator(@RequestParam(required = false) String stare, Model model) {
        adaugaInchirieriInModel(stare, null, null, null, null, model);
        model.addAttribute("utilizatori", inchiriereService.getUtilizatori());
        model.addAttribute("echipamente", inchiriereService.getEchipamente());
        return "utilizator";
    }

    @GetMapping("/admin")
    public String paginaAdmin(
            @RequestParam(required = false) String stare,
            @RequestParam(required = false) String utilizator,
            @RequestParam(required = false) String echipament,
            @RequestParam(required = false) String dataStart,
            @RequestParam(required = false) String dataFinal,
            Model model) {
        adaugaInchirieriInModel(stare, utilizator, echipament, dataStart, dataFinal, model);
        model.addAttribute("utilizator", utilizator);
        model.addAttribute("echipament", echipament);
        model.addAttribute("dataStart", dataStart);
        model.addAttribute("dataFinal", dataFinal);
        return "admin";
    }

    private void adaugaInchirieriInModel(String stare, String utilizator, String echipament, String dataStart, String dataFinal, Model model) {
        List<Inchiriere> inchirieriEntitati = inchiriereService.getInchirieri(stare, utilizator, echipament, dataStart, dataFinal);

        List<InchiriereDto> inchirieri = inchirieriEntitati
                .stream()
                .map(inchiriere -> new InchiriereDto(
                        inchiriere.getId(),
                        inchiriere.getUtilizator().getNume(),
                        inchiriere.getEchipament().getNume(),
                        inchiriere.getEchipament().getDescriere(),
                        inchiriere.getEchipament().isDisponibil() ? "da" : "nu",
                        inchiriere.getDataStart().toString(),
                        inchiriere.getDataFinal().toString(),
                        inchiriere.getScop(),
                        inchiriere.getStare()
                )).toList();

        model.addAttribute("inchirieri", inchirieri);
        model.addAttribute("stare", stare);
    }

    @PostMapping("/utilizator/inchirieri")
    public String adaugaInchiriere(
            @RequestParam Long utilizatorId,
            @RequestParam Long echipamentId,
            @RequestParam String dataStart,
            @RequestParam String dataFinal,
            @RequestParam String scop) {
        inchiriereService.adaugaInchiriere(utilizatorId, echipamentId, dataStart, dataFinal, scop);
        return "redirect:/utilizator";
    }

    @PostMapping("/utilizator/inchirieri/{id}/anuleaza")
    public String anuleaza(@PathVariable Long id) {
        inchiriereService.anuleaza(id);
        return "redirect:/utilizator";
    }

    @PostMapping("/admin/inchirieri/{id}/aproba")
    public String aproba(@PathVariable Long id) {
        inchiriereService.aproba(id);
        return "redirect:/admin";
    }

    @PostMapping("/admin/inchirieri/{id}/respinge")
    public String respinge(@PathVariable Long id) {
        inchiriereService.respinge(id);
        return "redirect:/admin";
    }

    @PostMapping("/admin/inchirieri/{id}/preluata")
    public String preluata(@PathVariable Long id) {
        inchiriereService.marcheazaPreluata(id);
        return "redirect:/admin";
    }

    @PostMapping("/admin/inchirieri/{id}/returnata")
    public String returnata(@PathVariable Long id) {
        inchiriereService.marcheazaReturnata(id);
        return "redirect:/admin";
    }

    @PostMapping("/admin/inchirieri/{id}/stare")
    public String modificaStare(@PathVariable Long id, @RequestParam String stare) {
        inchiriereService.modificaStare(id, stare);
        return "redirect:/admin";
    }
}
