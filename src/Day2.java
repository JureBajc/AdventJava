import java.nio.file.Files;
public class Day2 implements Day {
    @Override
    public void solve() throws Exception {
        String point = "roygbv";
        int position = 0;
        int moves = 0;

        for(String line : Files.readAllLines(java.nio.file.Paths.get("src/day2.txt"))) {
            for(char instruction : line.toCharArray()) {
                int target = point.indexOf(instruction);
                int distance = (target - position + point.length())
                        % point.length();
                if (distance == 0) {
                    distance = point.length();
                }
                moves += distance;
                position = target;
            }
        }
        System.out.println("moves: " + moves);
    }

}