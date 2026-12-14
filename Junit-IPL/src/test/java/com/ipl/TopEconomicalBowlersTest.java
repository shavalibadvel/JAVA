package com.ipl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static com.ipl.ScenariosTestUtils.balls;
import static com.ipl.ScenariosTestUtils.match;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("4. topEconomicalBowlers2015() Tests")
public class TopEconomicalBowlersTest {

    @Test
    @DisplayName("returns bowlers in ascending economy order")
    void ascendingEconomy() {
        List<String[]> matches = List.<String[]>of(match("1", "2015", "A", "B", "A"));

        List<String[]> deliveries = new ArrayList<>();
        deliveries.addAll(balls("1", "B", "CheapBowler",  60, 1));
        deliveries.addAll(balls("1", "B", "PriceyBowler", 60, 2));

        //List<Map.Entry<String, int[]>> r = com.ipl.Scenarios.topEconomicalBowlers2015(deliveries, matches, 5);
        List<Map.Entry<String, int[]>> r = Scenarios.topEconomicalBowlers2015(deliveries,matches,5);
        assertEquals(2, r.size());
        assertEquals("CheapBowler",  r.get(0).getKey());
        assertEquals("PriceyBowler", r.get(1).getKey());
    }

    @Test
    @DisplayName("respects topN limit")
    void topNLimit() {
        List<String[]> matches = List.<String[]>of(match("1", "2015", "A", "B", "A"));

        List<String[]> deliveries = new ArrayList<>();
        deliveries.addAll(balls("1", "B", "Bowler1", 60, 1));
        deliveries.addAll(balls("1", "B", "Bowler2", 60, 2));
        deliveries.addAll(balls("1", "B", "Bowler3", 60, 3));

        List<Map.Entry<String, int[]>> r = Scenarios.topEconomicalBowlers2015(deliveries, matches, 2);

        assertEquals(2, r.size());
    }
}
