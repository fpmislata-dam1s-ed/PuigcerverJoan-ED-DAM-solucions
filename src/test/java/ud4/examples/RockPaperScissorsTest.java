package ud4.examples;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static ud4.examples.RockPaperScissors.guanya;

class RockPaperScissorsTest {
    @DisplayName("Empats")
    @Nested
    class EmpatsTests {
        @DisplayName("Pedra VS Pedra -> Empat")
        @Test
        void pedraVsPedraShouldEmpat(){
            // Arrange
            String j1 = "pedra";
            String j2 = "pedra";
            int expected = 0;

            // Act
            int actual = guanya(j1, j2);

            // Assert
            assertEquals(expected, actual);
        }
        @DisplayName("Paper VS Paper -> Empat")
        @Test
        void paperVsPaperShouldEmpat(){
            // Arrange
            String j1 = "paper";
            String j2 = "paper";
            int expected = 0;

            // Act
            int actual = guanya(j1, j2);

            // Assert
            assertEquals(expected, actual);
        }
        @DisplayName("Tisores VS Tisores -> Empat")
        @Test
        void tisoresVsTisoresShouldEmpat(){
            // Arrange
            String j1 = "tisores";
            String j2 = "tisores";
            int expected = 0;

            // Act
            int actual = guanya(j1, j2);

            // Assert
            assertEquals(expected, actual);
        }
    }

    @DisplayName("Guanya jugador 1")
    @Nested
    class WinJugador1Tests {
        @DisplayName("Pedra VS Tisores -> Guanya jugador 1")
        @Test
        void pedraVsTisoresShouldWin1(){
            // Arrange
            String j1 = "pedra";
            String j2 = "tisores";
            int expected = 1;

            // Act
            int actual = guanya(j1, j2);

            // Assert
            assertEquals(expected, actual);
        }
        @DisplayName("Paper VS Pedra -> Guanya jugador 1")
        @Test
        void paperVsPedraShouldWin1(){
            // Arrange
            String j1 = "paper";
            String j2 = "pedra";
            int expected = 1;

            // Act
            int actual = guanya(j1, j2);

            // Assert
            assertEquals(expected, actual);
        }
        @DisplayName("Tisores VS Paper -> Guanya jugador 1")
        @Test
        void tisoresVsPaperShouldWin1(){
            // Arrange
            String j1 = "tisores";
            String j2 = "paper";
            int expected = 1;

            // Act
            int actual = guanya(j1, j2);

            // Assert
            assertEquals(expected, actual);
        }
    }

    @DisplayName("Guanya jugador 2")
    @Nested
    class WinJugador2Tests {
        @DisplayName("Pedra VS Paper -> Guanya jugador 2")
        @Test
        void pedraVsPaperShouldWin2(){
            // Arrange
            String j1 = "pedra";
            String j2 = "paper";
            int expected = 2;

            // Act
            int actual = guanya(j1, j2);

            // Assert
            assertEquals(expected, actual);
        }
        @DisplayName("Paper VS Tisores -> Guanya jugador 2")
        @Test
        void paperVsTisoresShouldWin2(){
            // Arrange
            String j1 = "paper";
            String j2 = "tisores";
            int expected = 2;

            // Act
            int actual = guanya(j1, j2);

            // Assert
            assertEquals(expected, actual);
        }
        @DisplayName("Tisores VS Pedra -> Guanya jugador 2")
        @Test
        void tisoresVsPedraShouldWin2(){
            // Arrange
            String j1 = "tisores";
            String j2 = "pedra";
            int expected = 2;

            // Act
            int actual = guanya(j1, j2);

            // Assert
            assertEquals(expected, actual);
        }
    }
}
