import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Stream;

/**
 * @author Kyle S. - 12/08/2026
 */
public class Part2 {
    
    /**
     * Enum to define allow us to easily convert between char input and a numeric equivalence.
     * Contains the forwardStepsTo algorithm that is based on clock arithmetic.
     */
    private enum Track {
        r,
        o,
        y,
        g,
        b,
        v;

        private static final int COUNT = values().length;

        // target - current ordinal is the exact delta. We subtract 1 from the count to account for an index base of 0.
        // modulo allows us to ignore overflow and place back at the beginning. We then add one to reset, otherwise the pointer would start at -1 for an overflow.
        int forwardStepsTo(Track target) {
            return ((target.ordinal() - this.ordinal() - 1 + COUNT) % COUNT) + 1;
        }
    }
    
    public static void main(String args[]) {
        final String fileName = "input.csv";
        final String controlInputs = readFileContents(fileName);

        if (controlInputs == null) {
            throw new RuntimeException("control input file cannot be null or empty");
        }

        int total_moves = movement(arrange_inputs(controlInputs));
        System.out.println(total_moves);
    }

    /**
     * Rearranges the input to provide the optimal (longest) path;
     * This means grouping all of the elements in order to create the largest gaps
     * @param pControlInputs
     * @return
     */
    private static Map<Character, Integer> arrange_inputs(String pInputString) {
        final Map<Character, Integer> instanceCountMap = new HashMap<>();

        for (char c : pInputString.toCharArray()) {
            if (instanceCountMap.containsKey(c)) {
                int currentCount = instanceCountMap.getOrDefault(c, 0);
                instanceCountMap.put(c, ++currentCount);
            } else {
                instanceCountMap.put(c, 1);
            }
        }
        return instanceCountMap;
    }

    /**
     * Perform the complete sequence of movements based on the control inputs.
     * 
     * @param pControlInputs complete string of control inputs
     * @return total number of moves made across the entire input set
     */
    private static int movement(Map<Character, Integer> pCountsMap) {
        Track currentPosition = Track.r;
        int totalMoves = 0;

        for (char character : pCountsMap.keySet()) {
            Track target = Track.valueOf(String.valueOf(character));
            int count = pCountsMap.getOrDefault(character, 0);
            if (count == 0) {
                continue;
            } 
            totalMoves += currentPosition.forwardStepsTo(target) + (count - 1) * Track.COUNT;
            currentPosition = target;
        }

        return totalMoves;
    }


    /**
     * Read the file contents and return the resulting input sequence string.
     * 
     * @param pFileName Name of the file to open.
     * @return String of instructions; null if file is invalid or not found.
     */
    private static String readFileContents(String pFileName) {
        try(Stream<String> lines = Files.lines(Paths.get(pFileName))) {
            final String instructions = lines.skip(0).findFirst().orElse("");

            return instructions;
        } catch (IOException e) {
            e.printStackTrace();
        }

        return null;
    }
}
