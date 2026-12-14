package com.ipl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static com.ipl.ScenariosTestUtils.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("5. playerTookMostCatchesByTeam() Tests")
class PlayerTookMostCatchesByTeamTest {

    @Test
    @DisplayName("prints the top catcher per bowling team")
    void printsTopCatcher() {
        List<String[]> matches = List.<String[]>of(match("1", "2015", "A", "B", "A"));

        List<String[]> deliveries = List.of(
                delivery("1", "B", "BowlerX", "0", "0", "0", "0", "catch", "Fielder1"),
                delivery("1", "B", "BowlerX", "0", "0", "0", "0", "catch", "Fielder1"),
                delivery("1", "B", "BowlerX", "0", "0", "0", "0", "catch", "Fielder2"),
                delivery("1", "A", "BowlerY", "0", "0", "0", "0", "catch", "Fielder3"));

        String out = captureStdout(() -> Scenarios.playerTookMostCatchesByTeam(deliveries, matches));

        assertAll(
                () -> assertTrue(out.contains("B")),
                () -> assertTrue(out.contains("Fielder1")),
                () -> assertTrue(out.contains("2")));
    }
}
