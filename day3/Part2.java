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
public class Part2 {
    /*
        Notes: A square could be defined by getting a pivot, scanning the rest of the row to the right finding each '#',
        then if we find the difference between them we can go down the same diff then diagonal.
        where pivot = x if there is two spaces then a #, then we have pivot + 3
        diff = target - pivot; down = target + diff, diagonal = (target + pivot) + (target + pivot)
        if all three find matches, then save the coordinates in an ordered list
    */

    record Coord(int row, int col) implements Comparable<Coord> {
        // check if two points are on the same column, if no then return -1 or 1, if yes, then compare the rows and return the result.
        @Override
        public int compareTo(Coord other) {
            int columnMatches = Integer.compare(this.col, other.col);
            return columnMatches != 0 ? columnMatches : Integer.compare(this.row, other.row);
        }
    }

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

                // checks our stragiht out square, then checks every combination of diagonal matches (this handles the rotation)
                for (int dr = 0; i + dr < rows; dr++) {
                    for (int dc = 1; j + dc < cols; dc++) {
                        int r1 = i + dr;
                        int c1 = j + dc;
                        int r2 = i + dc;
                        int c2 = j - dr;
                        int r3 = i + dr + dc; 
                        int c3 = j + dc - dr;


                        if (isTree(grid, r1, c1)
                                && isTree(grid, r2, c2)
                                && isTree(grid, r3, c3)) {
                            squares.add(Stream.of(
                                    new Coord(i, j),
                                    new Coord(r1, c1),
                                    new Coord(r2, c2),
                                    new Coord(r3, c3)
                            ).sorted().toList());
                        }
                    }
                }
            }
        }
        System.out.println(squares.size());
    }

    static boolean isTree(List<String> grid, int r, int c) {
        return r >= 0 && r < grid.size()
                && c >= 0 && c < grid.get(r).length()
                && grid.get(r).charAt(c) == '#';
    }
}