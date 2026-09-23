package com.example.Prova1.controller;

import com.example.Prova1.service.CandidatosTseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CandidaosTseController {

    private final CandidatosTseService candidatosTseService;

    public CandidaosTseController(CandidatosTseService candidatosTseService) {
        this.candidatosTseService = candidatosTseService;
    }

    @GetMapping("/")
    public String index(
            @RequestParam(required = false) String cargo,
            @RequestParam(required = false) String partido,
            @RequestParam(required = false) String texto,
            Model model) {
        var candidatos = candidatosTseService.filtrar(cargo, partido, texto);
        model.addAttribute("candidatos", candidatos);
        model.addAttribute("total", candidatos.size());
        model.addAttribute("cargos", candidatosTseService.listarCargos());
        model.addAttribute("partidos", candidatosTseService.listarPartidos());
        model.addAttribute("cargoSelecionado", cargo != null ? cargo : "");
        model.addAttribute("partidoSelecionado", partido != null ? partido : "");
        model.addAttribute("textoSelecionado", texto != null ? texto : "");
        return "index";
    }
}
