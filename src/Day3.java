import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
public class Day3 implements Day {
    @Override
    public void solve() throws Exception {
        List<String>lines=Files.readAllLines(Paths.get("src/day3.txt"));
        int rows=lines.size();
        int cols=lines.get(0).length();
        char[][]map=new char[rows][cols];
        int sqr=0;
        for(int i=0;i<rows;i++){
            map[i]=lines.get(i).toCharArray();
        }
        for(int row=0;row<rows;row++){
            for(int col=0;col<cols;col++){
                if(map[row][col]=='#'){
                for(int size=1;row+size<rows&&col+size<cols;size++){
                    if(map[row][col+size]=='#'&&map[row+size][col]=='#'&&map[row+size][col+size]=='#'){
                        sqr++;
                    }
                }
                }
            }
        }
        System.out.println("squares: "+sqr);
    }
}