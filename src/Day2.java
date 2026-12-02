/*
So it's three steps:

Read the lines into a list of IDs. There's a blank line at the end of the example, so make sure an empty line doesn't get counted as an ID.
Count how many times each ID appears.
Take the three IDs with the highest counts and multiply the IDs themselves, not their counts.

Ex Data:
roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
*/

public void main() throws IOException {
    String lines = Files.readString(Path.of("InputData/day2Input")).trim();
    String data = "obbvb";
    long answer = problemSolver(lines);
    long answer2 = problemSolverPart2(lines);
    System.out.println("Part1 :" + answer);
    System.out.println("Part2 :" + answer2);
}

//Time 25 mins to solve
public long problemSolver(String data) {
    String colors = "roygbv";
    long total = 0;
    int current = 0;
    for (int i = 0; i < data.length(); i++) {
        for (int j = 0; j < colors.length(); j++) {
            if (data.charAt(i) == colors.charAt(j)) {
                int distance = j - current;

                if (distance <= 0) {
                    distance += 6;
                }

                total += distance;
                current = j;
            }
        }
    }
    return total;
}

//Time 45 Mins
public long problemSolverPart2(String data) {
    String colors = "roygbv";
    long total = 0;
    int current = 0;
    int[] counts = new int[6];
    for (int i = 0; i < data.length(); i++) {
        counts[colors.indexOf(data.charAt(i))]++;
    }

    for (int i = 0; i < data.length(); i++) {
        for (int j = 0; j < 6; j++) {
            int target = (current - j + 6) % 6;

            if (counts[target] > 0) {
                int distance = target - current;
                if (distance <= 0) {
                    distance += 6;
                }

                total += distance;
                counts[target]--;
                current = target;
                break;
            }
        }
    }
    return total;
}