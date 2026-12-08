import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

/**
 * Advent of Code Day 1 Part 2
 * @author Kyle Sherman 12/7/2026
 */

/**
 * Reads input dataset and places values in a HashMap.
 * Parses the map to determine the three most common keys, then multiplies them together.
 */
public class Part2 {
    public static void main(String args[]) {
        final String fileName = "input.csv";
        final Map<Integer, Integer> foundMap = populateMapFromDataset(fileName);

        printOrderedMap(foundMap);
    }

    /**
     * Parse the input file and put the contents into a map.
     * 
     * @param pFileName Name of the input file.
     * @return Populated HashMap of the input file contents.
     */
    private static Map<Integer, Integer> populateMapFromDataset(String pFileName) {
        final Map<Integer, Integer> dataMap = new HashMap<>();

        try (Stream<String> lines = Files.lines(Paths.get(pFileName))) {
            final List<String[]> rows = lines
                .skip(0)
                .map(line -> line.split("\n"))
                .toList();
            for (String[] row : rows) {
                if (row != null && !row[0].trim().isBlank()) {
                    int column = Integer.parseInt(row[0].trim());
                    int currentCount = dataMap.getOrDefault(column, 0);
                    dataMap.put(column, currentCount + 1);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return dataMap;
    }

    /**
     * Returns the multiplied most common three values in the input set.
     * @param countMap Map of values read from the CSV file.
     */
    private static void printOrderedMap(Map<Integer, Integer> countMap) {
        final Long finalValue =
            countMap.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue()
                    .thenComparing(Map.Entry.comparingByKey())) 
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1, (a,b) -> a * b);

        System.out.println(finalValue);
    }
}
