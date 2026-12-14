package com.ipl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import static com.ipl.ScenariosTestUtils.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("3. extraRunsPerSeason() Tests")
public class ExtraRunsPerSeasonTest {

    @Test
    @DisplayName("sums extra runs conceded by each bowling team in the season")
    void sumsExtras() {
        List<String[]> matches = List.of(
                match("1", "2015", "SRH", "RCB", "SRH"),
                match("2", "2015", "MI",  "RPS", "MI"),
                match("3", "2016", "GL",  "KKR", "KKR"));

        List<String[]> deliveries = List.of(
                delivery("1", "RCB", "Mills", "0", "1", "0", "1", "", ""),
                delivery("1", "RCB", "Mills", "0", "0", "1", "1", "", ""),
                delivery("2", "RPS", "Dinda", "0", "3", "0", "3", "", ""),
                delivery("3", "KKR", "Boult", "0", "5", "0", "5", "", ""));

        Map<String, Integer> r =Scenarios.extraRunsPerSeason(deliveries,matches,2015);

        assertAll(
                () -> assertEquals(2, r.get("RCB")),
                () -> assertEquals(3, r.get("RPS")),
                () -> assertFalse(r.containsKey("KKR")));
    }
}
