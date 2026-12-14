package com.ipl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static com.ipl.ScenariosTestUtils.*;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("2. winsPerTeam() Tests")
public class WinsPerTeamTest {

    @Test
    @DisplayName("counts wins per team")
    void countsWins() {
        List<String[]> matches = List.of(
                match("1", "2015", "SRH", "RCB", "SRH"),
                match("2", "2015", "MI",  "RPS", "MI"),
                match("3", "2015", "GL",  "KKR", "KKR"),
                match("4", "2016", "SRH", "RCB", "SRH"),
                match("5", "2016", "MI",  "RPS", "MI"));

        Map<String, Long> r = Scenarios.winsPerTeam(matches);

        assertAll(
                () -> assertEquals(2L, r.get("SRH")),
                () -> assertEquals(2L, r.get("MI")),
                () -> assertEquals(1L, r.get("KKR")),
                () -> assertFalse(r.containsKey("RCB")));
    }
}
