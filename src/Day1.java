//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*
So it's three steps:

Read the lines into a list of IDs. There's a blank line at the end of the example, so make sure an empty line doesn't get counted as an ID.
Count how many times each ID appears.
Take the three IDs with the highest counts and multiply the IDs themselves, not their counts.

Ex Data:
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
*/

public void main() throws IOException {
    List<String> lines = Files.readAllLines(Path.of("InputData/day1Input"));

    List<Integer> data = new ArrayList<>();
    for (String line : lines) {
        if (!line.isBlank()) {
            data.add(Integer.parseInt(line.trim()));
        }
    }

    long part1 = problemSolver(data);
    long part2 = problemSolverPart2(data);
    System.out.println("Part 1: " + part1);
    System.out.println("part 2: " + part2);
}

//Time 35 mins to solve
public int problemSolver(List<Integer> data) {
    HashMap<Integer, Integer> answerHash = new HashMap<>();
    for (int i = 0; i < data.size(); i++) {
        answerHash.put(data.get(i), answerHash.getOrDefault(data.get(i), 0) + 1);
    }
    List<Integer> answerList = getTop3Keys(answerHash);
    int answer = 1;
    for (int i = 0; i < answerList.size(); i++){
        answer *= answerList.get(i);
    }
    return answer; // placeholder
}

public static List<Integer> getTop3Keys(Map<Integer, Integer> map) {
    Map.Entry<Integer, Integer> first = null;
    Map.Entry<Integer, Integer> second = null;
    Map.Entry<Integer, Integer> third = null;

    for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
        int val = entry.getValue();

        if (first == null || val > first.getValue()) {
            third = second;
            second = first;
            first = entry;
        } else if (second == null || val > second.getValue()) {
            third = second;
            second = entry;
        } else if (third == null || val > third.getValue()) {
            third = entry;
        }
    }

    List<Integer> top3 = new ArrayList<>(3);
    if (first != null) top3.add(first.getKey());
    if (second != null) top3.add(second.getKey());
    if (third != null) top3.add(third.getKey());

    return top3;
}


//Time 10 Mins to solve
public int problemSolverPart2(List<Integer> data) {
    HashMap<Integer, Integer> answerHash = new HashMap<>();
    for (int i = 0; i < data.size(); i++) {
        answerHash.put(data.get(i), answerHash.getOrDefault(data.get(i), 0) + 1);
    }
    List<Integer> answerList = getBottom3Keys(answerHash);
    int answer = 1;
    for (int i = 0; i < answerList.size(); i++){
        answer *= answerList.get(i);
    }
    return answer; // placeholder
}

public static List<Integer> getBottom3Keys(Map<Integer, Integer> map) {
    Map.Entry<Integer, Integer> first = null;
    Map.Entry<Integer, Integer> second = null;
    Map.Entry<Integer, Integer> third = null;

    for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
        int val = entry.getValue();

        if (first == null || val < first.getValue()) {
            third = second;
            second = first;
            first = entry;
        } else if (second == null || val < second.getValue()) {
            third = second;
            second = entry;
        } else if (third == null || val < third.getValue()) {
            third = entry;
        }
    }

    List<Integer> bottom3 = new ArrayList<>(3);
    if (first != null) bottom3.add(first.getKey());
    if (second != null) bottom3.add(second.getKey());
    if (third != null) bottom3.add(third.getKey());

    return bottom3;
}
