package br.edu.faculdade.jogos;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

public class jogosController {

    @GetMapping("/boas-vindas")
    public String boasVindas() {
        return "API de Jogos do Sandro — no ar!";
    }

    @GetMapping("/jogos-destaque")
    public Jogos destaque() {
        return new Jogos("The Witcher III", 16, "Aventura, RPG");
    }

    @GetMapping("/lista-jogos")
    public List<Jogos> jogos() {
        return List.of(
                new Jogos("EA FC 26", 12, "Futebol"),
                new Jogos("Roblox", 12, "Plataforma"),
                new Jogos("Dark Souls II Scholar of The First Sin", 16, "RPG, Fictício, Aventura"),
                new Jogos("GTA V", 16, "Mundo Aberto")
        );
    }

}
