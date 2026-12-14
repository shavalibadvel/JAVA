package com.ipl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import static com.ipl.ScenariosTestUtils.*;
import static org.junit.jupiter.api.Assertions.*;
@DisplayName("1. matchesPerYear() Tests")
class MatchesPerYearTest {

    @Test
    @DisplayName("counts matches grouped by season")
    void countsBySeason() throws IOException {
        String url="/Users/shavali/Documents/Java Learning/Junit-IPL/src/main/csv-files/matches.csv";
        List<String[]> matchesData=CSVReader.readCSV(url);
//        List<String[]> matches = List.of(
//                match("1", "2015", "SRH", "RCB", "SRH"),
//                match("2", "2015", "MI",  "RPS", "MI"),
//                match("3", "2015", "GL",  "KKR", "KKR"),
//                match("4", "2016", "SRH", "RCB", "SRH"),
//                match("5", "2016", "MI",  "RPS", "RPS"),
//                match("6", "2017", "MI",  "RPS", "MI"));
//
//        Map<String, Long> r = Scenarios.matchesPerYear(matches);
        Map<String, Long> r2 = Scenarios.matchesPerYear(matchesData);
        assertEquals(59,r2.get("2017"));

//        assertAll(
//                () -> assertEquals(3L, r.get("2015")),
//                () -> assertEquals(2L, r.get("2016")),
//                () -> assertEquals(1L, r.get("2017")),
//                () -> assertEquals(3,  r.size()),
//                () -> assertEquals(59,r2.get("2017")));

    }
}