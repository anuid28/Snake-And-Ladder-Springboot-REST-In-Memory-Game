package com.anurag.entity;
import lombok.Data;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

@Data
public class Players {
    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z0-9]{3,6}$");
    private static final int MIN_PLAYER_COUNT=2;
    private static final int MAX_PLAYER_COUNT=4;
    private static final String PLAYER_NAME_VALIDATION_ERROR_MSG =
            "Player names must be unique, alphanumeric with min length 3 and max length 6";
    private static final String PLAYER_COUNT_VALIDATION_ERROR_MSG ="Minimum 2 and maximum 4 player can play.";

    private List<Player> playerList = new ArrayList<>();

    public void setPlayerList(List<String> playerNames) {
        this.playerList.clear();

        if (playerNames == null || playerNames.isEmpty()) {
            throw new IllegalArgumentException(PLAYER_NAME_VALIDATION_ERROR_MSG);
        }

        Set<String> seenNames = new HashSet<>();
        if((playerNames.size()>MAX_PLAYER_COUNT)||(playerNames.size()<MIN_PLAYER_COUNT)){
            throw new IllegalArgumentException(PLAYER_COUNT_VALIDATION_ERROR_MSG);
        }

        for (int i = 0; i < playerNames.size(); i++) {
            String rawName = playerNames.get(i);
            String trimmedName = (rawName != null) ? rawName.trim() : "";


            if (!USERNAME_PATTERN.matcher(trimmedName).matches()) {
                throw new IllegalArgumentException(PLAYER_NAME_VALIDATION_ERROR_MSG);
            }


            if (!seenNames.add(trimmedName)) {
                throw new IllegalArgumentException(PLAYER_NAME_VALIDATION_ERROR_MSG);
            }

            Player player = new Player();
            player.setPlayerId(i + 1);
            player.setName(trimmedName);
            player.setCurrentPosition(0);
            this.playerList.add(player);
        }
    }
}
