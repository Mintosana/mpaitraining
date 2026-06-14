package org.example.exam2.controller;

import org.example.exam2.dto.ComandaDto;
import org.example.exam2.model.Comanda;
import org.example.exam2.service.ComandaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ComandaController {
    private final ComandaService comandaService;

    public ComandaController(ComandaService comandaService) {
        this.comandaService = comandaService;
    }

    @GetMapping("/")
    public String redirectHome() {
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/client")
    public String paginaClient(@RequestParam(required = false) String status, Model model){
        adaugaComenziInModel(status, model);
        return "client";
    }

    @GetMapping("/admin")
    public String paginaAdmin(@RequestParam(required = false) String status, Model model){
        adaugaComenziInModel(status, model);
        return "admin";
    }

    private void adaugaComenziInModel(String status, Model model) {
        List<Comanda> comenziEntitati = comandaService.getComenzi(status);
        List<ComandaDto> comenzi = comenziEntitati
                        .stream()
                        .map(comanda -> new ComandaDto(
                                        comanda.getId(),
                                        comanda.getProdus(),
                                        comanda.getCantitate(),
                                        comanda.getData().toString(),
                                        comanda.getStatus(),
                                        comanda.getClient().getNume()
                        )).toList();
       model.addAttribute("comenzi", comenzi);
       model.addAttribute("status", status);
    }

    @PostMapping("/admin/comenzi/{id}/status")
    public String updateStatus(@PathVariable Long id,@RequestParam String status){
        comandaService.modificaStatus(id,status);
        return "redirect:/admin";
    }

    @PostMapping("/client/comenzi/{id}/anuleaza")
    public String anuleazaComanda(@PathVariable Long id){
        comandaService.anuleazaComanda(id);
        return "redirect:/client";
    }
}
