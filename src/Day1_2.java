import java.nio.file.Files;

public class Day1_2 implements Day {
    @Override
    public void solve() throws Exception {
        int [] st =new int[10000000];
        int [] mult = new int[3];
        for(String line : Files.readAllLines(java.nio.file.Paths.get("src/day1.txt"))) {
            int id=Integer.parseInt(line.trim());
            st[id]++;
        }
        for(int i=0;i<3;i++){
            int minid=-1;
            for(int j =0;j<st.length;j++){
                if(st[j]>0&&(minid==-1 || st[j]<st[minid])){
                    minid=j;
                }
            }
            mult[i] = minid;
            st[minid]=0;
        }
        System.out.println("mult: " +mult[0]*mult[1]*mult[2]);
    }
}