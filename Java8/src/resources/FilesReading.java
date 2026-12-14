package resources;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FilesReading {
    static List<String[]> csvFileReader(String path) throws IOException {
        List<String[]> csvFileStore=new ArrayList<>();
        BufferedReader br= Files.newBufferedReader(Path.of(path));
        String line;
        if ((line = br.readLine()) != null) {
            String[] headers = parseCsvLine(line);
            Arrays.stream(headers).forEach(System.out::println);
        }
        while((line=br.readLine())!=null){
            csvFileStore.add(parseCsvLine(line));
        }
        br.close();
        return csvFileStore;
    }

    private static String[] parseCsvLine(String line) {
        String[] tokens = line.split(",(?=([^\"]*\"[^\"]*\")*[^\"]*$)", -1);
        for (int i = 0; i < tokens.length; i++) {
            tokens[i] = tokens[i].trim();
            if (tokens[i].startsWith("\"") && tokens[i].endsWith("\"") && tokens[i].length() >= 2) {
                tokens[i] = tokens[i].substring(1, tokens[i].length() - 1);
            }
        }
        return tokens;
    }
    public static void main(String[] args) throws IOException {
        String matchesPath="/Users/shavali/Documents/Java Learning/Java8/src/resources/matches.csv";
        List<String[] > matches=csvFileReader(matchesPath);
    }
}
