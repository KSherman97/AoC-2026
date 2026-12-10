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
 * @author Kyle S. - 12/09/2026
 */
public class Part1 {
    /*
        Notes: A square could be defined by getting a pivot, scanning the rest of the row to the right finding each '#',
        then if we find the difference between them we can go down the same diff then diagonal.
        where pivot = x if there is two spaces then a #, then we have pivot + 3
        diff = target - pivot; down = target + diff, diagonal = (target + pivot) + (target + pivot)
        if all three find matches, then save the coordinates in an ordered list
    */

    // record is used because it is singleton in nature and prevents duplicates
    record Coord(int row, int col) { }
    
    public static void main(String args[]) {
        final String fileName = "input.csv";
        final List<String> grid;

        try { 
            grid = Files.readAllLines(Path.of(fileName));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        final int rows = grid.size();
        final int cols = grid.get(0).length();
        List<List<Coord>> squares = new ArrayList<>();

        // since we have a square, we can check pivot + 1x + 1y + 1x1y
        // then grow out 1 over, 1 down, then diagonal.
        // dumb traversal
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid.get(i).charAt(j) != '#') { 
                    continue;
                }

                int maxD = Math.min(rows - 1 - i, cols - 1 - j);
                for (int d = 1; d <= maxD; d++) {
                    if (grid.get(i).charAt(j + d) == '#'
                            && grid.get(i + d).charAt(j) == '#'
                            && grid.get(i + d).charAt(j + d) == '#') {
                        squares.add(List.of(
                            new Coord(i, j),
                            new Coord(i + d, j),
                            new Coord(i, j + d),
                            new Coord(i + d, j + d)
                        ));
                    }
                }
            }
        }

        System.out.println(squares.size());
    }
}
