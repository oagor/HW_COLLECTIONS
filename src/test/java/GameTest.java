package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest {

    @Test
    void shouldReturnFirstPlayerWins() {
        Game game = new Game();
        Player player1 = new Player(1, "Vasya", 10);
        Player player2 = new Player(2, "Petya", 5);

        game.register(player1);
        game.register(player2);

        assertEquals(1, game.round("Vasya", "Petya"));
    }

    @Test
    void shouldReturnSecondPlayerWins() {
        Game game = new Game();
        Player player1 = new Player(1, "Vasya", 5);
        Player player2 = new Player(2, "Petya", 10);

        game.register(player1);
        game.register(player2);

        assertEquals(2, game.round("Vasya", "Petya"));
    }

    @Test
    void shouldReturnDraw() {
        Game game = new Game();
        Player player1 = new Player(1, "Vasya", 10);
        Player player2 = new Player(2, "Petya", 10);

        game.register(player1);
        game.register(player2);

        assertEquals(0, game.round("Vasya", "Petya"));
    }

    @Test
    void shouldThrowExceptionIfFirstPlayerNotRegistered() {
        Game game = new Game();
        Player player2 = new Player(2, "Petya", 10);

        game.register(player2);

        assertThrows(NotRegisteredException.class, () -> game.round("Vasya", "Petya"));
    }

    @Test
    void shouldThrowExceptionIfSecondPlayerNotRegistered() {
        Game game = new Game();
        Player player1 = new Player(1, "Vasya", 10);

        game.register(player1);

        assertThrows(NotRegisteredException.class, () -> game.round("Vasya", "Petya"));
    }

    @Test
    void shouldThrowExceptionIfBothPlayersNotRegistered() {
        Game game = new Game();

        assertThrows(NotRegisteredException.class, () -> game.round("Vasya", "Petya"));
    }
}
