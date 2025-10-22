package es.upm.etsisi.poo.Kata;

import es.upm.etsisi.poo.kataGameScoring.TennisGameScoring;
import org.junit.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.Assert.assertEquals;

public class BasicScoringTest {
    @Test
    public void on0_0score_shouldReturnLoveLove() {
        //Arrange
        TennisGameScoring tennisGameScoring = new TennisGameScoring();

        //Act
        String result = tennisGameScoring.transformScoreToText(0, 0);

        //Assert
        assertEquals("Love-Love", result);
    }

    @Test
    public void on0_1score_shouldReturnLoveFifteen() {
        //Arrange
        TennisGameScoring tennisGameScoring = new TennisGameScoring();

        //Act
        String result = tennisGameScoring.transformScoreToText(0, 1);

        //Assert
        assertEquals("Love-Fifteen", result);
    }

    @Test
    public void on1_2score_shouldReturnFifteenThirty() {
        //Arrange
        TennisGameScoring tennisGameScoring = new TennisGameScoring();

        //Act
        String result = tennisGameScoring.transformScoreToText(1, 2);

        //Assert
        assertEquals("Fifteen-Thirty", result);
    }

    @Test
    public void on2_3score_shouldReturnFifteenThirty() {
        //Arrange
        TennisGameScoring tennisGameScoring = new TennisGameScoring();

        //Act
        String result = tennisGameScoring.transformScoreToText(2, 3);

        //Assert
        assertEquals("Thirty-Forty", result);
    }

    @Test
    public void on3_3score_shouldReturnDeuce() {
        //Arrange
        TennisGameScoring tennisGameScoring = new TennisGameScoring();

        //Act
        String result = tennisGameScoring.transformScoreToText(3, 3);

        //Assert
        assertEquals("Deuce", result);
    }

    @Test
    public void on3_4score_shouldReturnAdvantagePlayer2() {
        //Arrange
        TennisGameScoring tennisGameScoring = new TennisGameScoring();

        //Act
        String result = tennisGameScoring.transformScoreToText(3, 4);

        //Assert
        assertEquals("Advantage player 2", result);
    }

    @Test
    public void on4_3score_shouldReturnAdvantagePlayer2() {
        //Arrange
        TennisGameScoring tennisGameScoring = new TennisGameScoring();

        //Act
        String result = tennisGameScoring.transformScoreToText(4, 3);

        //Assert
        assertEquals("Advantage player 1", result);
    }

    @Test
    public void on5_3score_shouldReturnPlayer1wins() {
        //Arrange
        TennisGameScoring tennisGameScoring = new TennisGameScoring();

        //Act
        String result = tennisGameScoring.transformScoreToText(5, 3);

        //Assert
        assertEquals("player 1 wins", result);
    }

    @Test
    public void on3_5score_shouldReturnPlayer2wins() {
        //Arrange
        TennisGameScoring tennisGameScoring = new TennisGameScoring();

        //Act
        String result = tennisGameScoring.transformScoreToText(3, 5);

        //Assert
        assertEquals("player 2 wins", result);
    }

    @Test
    public void on7_5score_shouldReturnPlayer1wins() {
        //Arrange
        TennisGameScoring tennisGameScoring = new TennisGameScoring();

        //Act
        String result = tennisGameScoring.transformScoreToText(7, 5);

        //Assert
        assertEquals("player 1 wins", result);
    }

    @Test
    public void on5_7score_shouldReturnPlayer1wins() {
        //Arrange
        TennisGameScoring tennisGameScoring = new TennisGameScoring();

        //Act
        String result = tennisGameScoring.transformScoreToText(5, 7);

        //Assert
        assertEquals("player 2 wins", result);
    }

    public static Stream<Arguments> myMethodSource() {
        return Stream.of(
                Arguments.of(0, 0, "Love-Love"),
                Arguments.of(1, 0, "Fifteen-Love"),
                Arguments.of(2, 0, "Thirty-Love"),
                Arguments.of(3, 0, "Forty-Love"),
                Arguments.of(3, 3, "Deuce"),
                Arguments.of(4, 3, "Advantage player 1"),
                Arguments.of(3, 4, "Advantage player 2"),
                Arguments.of(5, 3, "player 1 wins"),
                Arguments.of(3, 5, "player 2 wins")
        );
    }

    @ParameterizedTest
    @MethodSource("myMethodSource")
    void checkScoresTest(int player1Score, int player2Score, String expected) {
        TennisGameScoring tennisGameScoring = new TennisGameScoring();
        String resul = tennisGameScoring.transformScoreToText(player1Score, player2Score);
        assertEquals(expected, resul);
    }


    private static Stream<Arguments> myMethodSources() {
        return Stream.of(
                Arguments.of(0, 0, "Love-Love"),
                Arguments.of(1, 0, "Fifteen-Love"),
                Arguments.of(0, 1, "Love-Fifteen"),
                Arguments.of(1, 1, "Fifteen-Fifteen"),
                Arguments.of(2, 0, "Thirty-Love"),
                Arguments.of(2, 1, "Thirty-Fifteen"),
                Arguments.of(2, 2, "Thirty-Thirty"),
                Arguments.of(3, 0, "Forty-Love"),
                Arguments.of(3, 1, "Forty-Fifteen"),
                Arguments.of(3, 2, "Forty-Thirty"),
                Arguments.of(3, 3, "Deuce"),
                Arguments.of(4, 3, "Advantage player 1"),
                Arguments.of(3, 4, "Advantage player 2"),
                Arguments.of(5, 3, "player 1 wins"),
                Arguments.of(3, 5, "player 2 wins")
        );
    }

    @ParameterizedTest
    @MethodSource("myMethodSource")
    void checkScoressTest(Arguments arguments) {
        TennisGameScoring tennisGameScoring = new TennisGameScoring();
        Object[] argumentos = arguments.get();
        String resul = tennisGameScoring.transformScoreToText(Integer.parseInt((String) argumentos[0]), Integer.parseInt((String) argumentos[1]));
        assertEquals(argumentos[2], resul);
    }


}
