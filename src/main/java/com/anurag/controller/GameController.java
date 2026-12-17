package com.anurag.controller;


import com.anurag.dto.NewGame;
import com.anurag.dto.NextMove;
import com.anurag.dto.StartGameRequest;
import com.anurag.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;


import java.util.*;

@RestController
@RequestMapping("/Game")
public class GameController {

    @Autowired
    GameService gameService;

    @PostMapping("/startNewGame")
    public ResponseEntity<NewGame> startNewGame(@RequestBody StartGameRequest request) {
        List<String> playerNames = request.getData().getPlayerNames();
        NewGame newGame = gameService.loadGame(playerNames);
        return new ResponseEntity<NewGame>(newGame, HttpStatus.OK);
    }

    @GetMapping("/nextMove")
    private ResponseEntity<?> nextMove() {
        NextMove nextmove = gameService.nextMove();
        return new ResponseEntity<NextMove>(nextmove, HttpStatus.OK);
    }

}
