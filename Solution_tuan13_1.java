import java.io.*;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'connectedCell' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts 2D_INTEGER_ARRAY matrix as parameter.
     */

    public static int connectedCell(List<List<Integer>> matrix) {
        if (matrix == null || matrix.isEmpty() || matrix.get(0).isEmpty()) {
            return 0;
        }

        int rows = matrix.size();
        int cols = matrix.get(0).size();
        int maxRegion = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (matrix.get(r).get(c) == 1) {
                    maxRegion = Math.max(maxRegion, dfs(matrix, r, c, rows, cols));
                }
            }
        }

        return maxRegion;
    }

    private static int dfs(List<List<Integer>> matrix, int r, int c, int rows, int cols) {
        // Check bounds and if the cell is filled (1)
        if (r < 0 || r >= rows || c < 0 || c >= cols || matrix.get(r).get(c) == 0) {
            return 0;
        }

        // Mark the cell as visited by setting it to 0
        matrix.get(r).set(c, 0);
        int count = 1;

        // Explore all 8 adjacent directions
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr != 0 || dc != 0) {
                    count += dfs(matrix, r + dr, c + dc, rows, cols);
                }
            }
        }

        return count;
    }
}

public class Solution_tuan13_1 {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        int m = Integer.parseInt(bufferedReader.readLine().trim());

        List<List<Integer>> matrix = new ArrayList<>();

        IntStream.range(0, n).forEach(i -> {
            try {
                matrix.add(
                    Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                        .map(Integer::parseInt)
                        .collect(toList())
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        int result = Result.connectedCell(matrix);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
