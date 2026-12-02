import java.io.IOException;
import java.nio.file.Files;
public class Day1 implements Day {
    @Override
    public void solve() throws IOException {
        int[] st = new int[10000000];
        int[] mult = new int[3];
        for(String line : Files.readAllLines(java.nio.file.Paths.get("src/day1.txt"))) {
            int id=Integer.parseInt(line.trim());
            st[id]++;
        }
        for(int i=0;i<3;i++){
            int maxid=0;
            for(int j =0;j<st.length;j++){
                if(st[j]>st[maxid]){
                    maxid=j;
                }
            }
            mult[i] = maxid;
            st[maxid]=0;
        }
        System.out.println("mult: " +mult[0]*mult[1]*mult[2]);
    } 
}