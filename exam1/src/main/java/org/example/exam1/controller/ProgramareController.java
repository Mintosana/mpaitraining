package org.example.exam1.controller;

import org.example.exam1.dto.ProgramareDto;
import org.example.exam1.model.Programare;
import org.example.exam1.service.ProgramareService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ProgramareController {

    private final ProgramareService programareService;

    public ProgramareController(ProgramareService programareService) {
        this.programareService = programareService;
    }

    @GetMapping("/")
    public String redirectHome() {
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/pacient")
    public String paginaPacient(@RequestParam(required = false) String stare, Model model) {
        adaugaProgramariInModel(stare, null, null, null, null, model);
        model.addAttribute("pacienti", programareService.getPacienti());
        model.addAttribute("medici", programareService.getMedici());
        return "pacient";
    }

    @GetMapping("/admin")
    public String paginaAdmin(
            @RequestParam(required = false) String stare,
            @RequestParam(required = false) String pacient,
            @RequestParam(required = false) String medic,
            @RequestParam(required = false) String dataStart,
            @RequestParam(required = false) String dataEnd,
            Model model) {
        adaugaProgramariInModel(stare, pacient, medic, dataStart, dataEnd, model);
        model.addAttribute("pacient", pacient);
        model.addAttribute("medic", medic);
        model.addAttribute("dataStart", dataStart);
        model.addAttribute("dataEnd", dataEnd);
        return "admin";
    }

    private void adaugaProgramariInModel(String stare, String pacient, String medic, String dataStart, String dataEnd, Model model) {
        List<Programare> programariEntitati = programareService.getProgramari(stare, pacient, medic, dataStart, dataEnd);

        List<ProgramareDto> programari = programariEntitati
                .stream()
                .map(programare -> new ProgramareDto(
                        programare.getId(),
                        programare.getPacient().getNume(),
                        programare.getMedic().getNume(),
                        programare.getMedic().getSpecializare(),
                        programare.getData().toString(),
                        programare.getOra().toString(),
                        programare.getMotiv(),
                        programare.getStare()
                )).toList();

        model.addAttribute("programari", programari);
        model.addAttribute("stare", stare);
    }

    @PostMapping("/pacient/programari")
    public String adaugaProgramare(
            @RequestParam Long pacientId,
            @RequestParam Long medicId,
            @RequestParam String data,
            @RequestParam String ora,
            @RequestParam String motiv) {
        programareService.adaugaProgramare(pacientId, medicId, data, ora, motiv);
        return "redirect:/pacient";
    }

    @PostMapping("/pacient/programari/{id}/anuleaza")
    public String anuleazaProgramare(@PathVariable Long id) {
        programareService.anuleazaProgramare(id);
        return "redirect:/pacient";
    }

    @PostMapping("/admin/programari/{id}/confirma")
    public String confirmaProgramare(@PathVariable Long id) {
        programareService.confirmaProgramare(id);
        return "redirect:/admin";
    }

    @PostMapping("/admin/programari/{id}/efectuata")
    public String marcheazaEfectuata(@PathVariable Long id) {
        programareService.marcheazaEfectuata(id);
        return "redirect:/admin";
    }

    @PostMapping("/admin/programari/{id}/stare")
    public String modificaStare(@PathVariable Long id, @RequestParam String stare) {
        programareService.modificaStare(id, stare);
        return "redirect:/admin";
    }
}
