package com.anurag.dto;

import lombok.Data;

import java.util.List;
@Data
public class StartGameRequest {
    private GameData data;

    @Data
    public static class GameData {
        private List<String> playerNames;
    }
}
