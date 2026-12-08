import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

/**
 * @author Kyle S. - 12/08/2026
 */
public class Part1 {
    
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

        int total_moves = movement(controlInputs);
        System.out.println(total_moves);
    }

    /**
     * Perform the complete sequence of movements based on the control inputs.
     * 
     * @param pControlInputs complete string of control inputs
     * @return total number of moves made across the entire input set
     */
    private static int movement(String pControlInputs) {
        Track currentPosition = Track.r;
        int totalMoves = 0;

        for (char move : pControlInputs.toCharArray()) {
            if (Character.isWhitespace(move) || move == ',') {
                continue;
            }

            Track target = Track.valueOf(String.valueOf(move));
            totalMoves += currentPosition.forwardStepsTo(target);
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
        final ArrayList<Track> contents = new ArrayList<>();

        try(Stream<String> lines = Files.lines(Paths.get(pFileName))) {
            final String instructions = lines.skip(0).findFirst().orElse("");

            return instructions;
        } catch (IOException e) {
            e.printStackTrace();
        }

        return null;
    }
}
