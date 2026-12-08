/*
Day 3: Foggy Forest

Count every square in the grid that has a tree (#) on all four corners.
Squares are grid-aligned (sides go straight up/down and left/right, no diagonals),
and they can be any size from 2x2 up to as big as the map allows.

So it's three steps:

Read the lines into a 2D grid of chars (skip the blank line at the end).
Treat each tree as the top-left corner and try every side length d = 1, 2, 3, ...
For each size, check the other three corners: (r, c+d), (r+d, c), (r+d, c+d). If all three are trees, count it.

Ex Data (should give 5 squares, four small and one large):
#.#.#
.....
#.#.#
.....
#.#.#

A 5x5 grid of all # should give 30 (16 + 9 + 4 + 1).
*/

public void main() throws IOException {
    List<String> lines = Files.readAllLines(Path.of("InputData/day3Input"));

    List<String> data = new ArrayList<>();
    for (String line : lines) {
        if (!line.isBlank()) {
            data.add(line.trim());
        }
    }

    long answer = problemSolver(data);
    long answer2 = problemSolverPart2(data);
    System.out.println("Part1 :" + answer);
    System.out.println("Part2 :" + answer2);
}

//Time 36 mins to solve
public long problemSolver(List<String> data) {
    long total = 0;
    int rows = data.size();
    int cols = data.get(0).length();
    for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
            if (data.get(r).charAt(c) != '#') {
                continue;
            }

            for (int d = 1; r + d < rows && c + d < cols; d++) {
                if (data.get(r).charAt(c + d) == '#'
                        && data.get(r + d).charAt(c) == '#'
                        && data.get(r + d).charAt(c + d) == '#') {
                    total++;
                }
            }
        }
    }
    return total;
}

//Time 60 mins to solve
public long problemSolverPart2(List<String> data) {
    long total = 0;
    int rows = data.size();
    int cols = data.get(0).length();
    for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
            if (data.get(r).charAt(c) != '#') {
                continue;
            }
            for (int dc = 1; dc < cols; dc++) {
                for (int dr = 0; dr < rows; dr++) {
                    if (isTree(data, r + dr, c + dc)
                            && isTree(data, r + dr + dc, c + dc - dr)
                            && isTree(data, r + dc, c - dr)) {
                        total++;
                    }
                }
            }
        }
    }
    return total;
}

public static boolean isTree(List<String> data, int r, int c) {
    if (r < 0 || r >= data.size() || c < 0 || c >= data.get(r).length()) {
        return false;
    }
    return data.get(r).charAt(c) == '#';
}
