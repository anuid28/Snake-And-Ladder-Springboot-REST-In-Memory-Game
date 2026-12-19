package com.anurag.dto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NextMoveRequest {

    @NotNull(message = "Request data must not be null")
    @Valid // Crucial: tells Spring to also validate fields inside NextMoveData
    private NextMoveData data;

    @Data
    public static class NextMoveData {

        @NotBlank(message = "Game ID must not be empty")
        private String gameId;
    }
}
