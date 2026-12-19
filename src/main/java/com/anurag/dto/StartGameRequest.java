package com.anurag.dto;

import lombok.Data;

import java.util.List;
@Data
public class StartGameRequest {
    private RequestData data;

    @Data
    public static class RequestData {
        private List<String> playerNames;
    }
}
