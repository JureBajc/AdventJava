import java.nio.file.Files;
import java.nio.file.Paths;
public class App {
    public static void main(String[] args) throws Exception {
        day1();
        day2();
        
    }
    public static void day1() throws Exception {
        int[] st = new int[10000000];
        int[] mult = new int[3];
        for(String line : Files.readAllLines(Paths.get("src/day1.txt"))) {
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

    public static void day2() throws Exception {
        int [] st =new int[10000000];
        int [] mult = new int[3];

        for(String line : Files.readAllLines(Paths.get("src/day1.txt"))) {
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