package com.anurag.dto;

import com.anurag.entity.GameBoard;
import com.anurag.entity.Players;
import com.anurag.entity.SnakeAndLadder;
import lombok.Data;

@Data
public class NewGame {
    String gameId;
    GameBoard gameBoard;
    SnakeAndLadder snakeAndLadder;
    Players players;

}
