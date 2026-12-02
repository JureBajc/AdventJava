import java.nio.file.Files;
public class Day2_2 implements Day{
    @Override 
    public void solve() throws Exception{
        String point="roygbv";
        int[]st=new int[point.length()];
        int position=0;
        int moves=0;

        for(String line : Files.readAllLines(java.nio.file.Paths.get("src/day2.txt"))) {
            for(char instruction : line.toCharArray()) {
                int target=point.indexOf(instruction);
                st[target]++;
            }
            for(int i=0;i<point.length();i++){
                int target=(point.length()-i)%point.length();
                if(st[target]>0){
                    int distance=target-position;
                    if(distance<=0){
                        distance+=point.length();
                    }
                    moves+=distance;
                    moves+=(st[target]-1)*point.length();
                    position=target;
                }
            }
        }
        System.out.println("moves: "+moves);
    }
}