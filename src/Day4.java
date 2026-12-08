/*
Problem notes:


Ex Data:

*/

public void main() throws IOException {
    List<String> lines = Files.readAllLines(Path.of("InputData/day4Input"));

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

//Time  mins to solve
public long problemSolver(List<String> data) {
    long total = 0;
    return total;
}

//Time  mins to solve
public long problemSolverPart2(List<String> data) {
    long total = 0;
    return total;
}
