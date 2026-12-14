package com.ipl;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        String matchesUrl="/Users/shavali/Documents/Java Learning/Junit-IPL/src/main/csv-files/matches.csv";
        String deliveriesUrl="/Users/shavali/Documents/Java Learning/Junit-IPL/src/main/csv-files/deliveries.csv";
        var csvReader = new CSVReader();
        List<String[]> matches=csvReader.readCSV(matchesUrl);
        List<String[]> deliveries= csvReader.readCSV(deliveriesUrl);
        var data=com.ipl.Scenarios.matchesPerYear(matches);
        System.out.println(data.get("2017"));
//        var data=com.ipl.Scenarios.winsPerTeam(matches);
//        System.out.println(data);
//        var data=Scenarios.extraRunsPerSeason(deliveries,matches,2015);
//        System.out.println(data);
    }
}
