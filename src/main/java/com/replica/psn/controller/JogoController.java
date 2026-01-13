package com.replica.psn.controller;

import com.replica.psn.model.Jogo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jogos")
public class JogoController {


    @GetMapping
    public ResponseEntity<JogosAgrupados> listarTodos(){
        var listaJogosMaisNovos = List.of(
                new Jogo(1L,"Spider-man 2",null,"/src/assets/images/game1.jpg" ,400.00,"Heroi"),
                new Jogo(2L,"Elden Ring",null,"/src/assets/images/game2.jpg" ,400.00,"Souls Like"),
                new Jogo(3L,"God of War Ragnarök",null,"/src/assets/images/game3.jpg" ,400.00,"RPG"),
                new Jogo(4L,"Resident Evil 4",null,"/src/assets/images/game4.jpg" ,400.00,"Terror"),
                new Jogo(5L,"Cyberpunk 2077",null,"/src/assets/images/game5.jpg" ,400.00,"Futurista")
        );

            var listaJogosMaisVendidos = List.of(
                new Jogo(1L,"GTA V",null,"/src/assets/images/game6.jpg" ,400.00,"Ação"),
                new Jogo(2L,"Shadow of the Colossus",null,"/src/assets/images/game7.jpg" ,400.00,"Aventura"),
                new Jogo(3L,"Call of Duty: Warzone",null,"/src/assets/images/game8.jpg" ,400.00,"Tiro"),
                new Jogo(4L,"Fortnite",null,"/src/assets/images/game9.jpg" ,400.00,"Tiro"),
                new Jogo(5L,"Minecraft",null,"/src/assets/images/game10.jpg" ,400.00,"Aventura")
        );

        return ResponseEntity.ok(new JogosAgrupados(listaJogosMaisNovos, listaJogosMaisVendidos));
    }
    public record JogosAgrupados(List<Jogo> maisNovos, List<Jogo> maisVendidos) {}
}

