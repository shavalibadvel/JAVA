package com.ipl;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {
    public static List<String[]> readCSV(String path) throws IOException  {
        List<String[]> result = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(Paths.get(path))) {
            parseCsvLine(br.readLine());
            String line;
            while ((line = br.readLine()) != null) result.add(parseCsvLine(line));
        }
        return result;



    }
    public static String[] parseCsvLine(String line) throws IOException {
        if (line == null || line.isEmpty()) return new String[0];
        List<String> fields = new ArrayList<>(24);
        StringBuilder sb = new StringBuilder(64);
        boolean inQuotes = false;

        for (int i = 0, n = line.length(); i < n; i++) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    if (i + 1 < n && line.charAt(i + 1) == '"') { sb.append('"'); i++; }
                    else inQuotes = false;
                } else sb.append(c);
            } else {
                if (c == '"') inQuotes = true;
                else if (c == ',') { fields.add(sb.toString().trim()); sb.setLength(0); }
                else sb.append(c);
            }
        }
        fields.add(sb.toString().trim());
        return fields.toArray(new String[0]);
    }


}
