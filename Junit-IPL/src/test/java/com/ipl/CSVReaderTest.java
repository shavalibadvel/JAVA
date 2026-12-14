package com.ipl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.Arrays;

class CSVReaderTest {
    @Test
    void testingMatchesDataNotNull() throws IOException  {
        String matchesUrl="/Users/shavali/Documents/Java Learning/Junit-IPL/src/main/csv-files/matches.csv";

        Assertions.assertNotNull(CSVReader.readCSV(matchesUrl));
    }
    @Test
    void testingMatchesDataNull() throws IOException  {
        String matchesUrl="/Users/shavali/Documents/Java Learning/Junit-IPL/src/main/csv-files/matches.csv";

        var result = CSVReader.readCSV(matchesUrl);
        Assertions.assertNotNull(CSVReader.parseCsvLine(Arrays.toString(result.get(0))));
    }
    @Test
    void testingDeliveryDataNull() throws IOException  {
        String deliveryUrl="/Users/shavali/Documents/Java Learning/Junit-IPL/src/main/csv-files/deliveries.csv";
        var csvReader = new CSVReader();
        Assertions.assertNotNull(csvReader.readCSV(deliveryUrl));
    }
}