package PatternQuestions;

//0 0 0 0 0 0 0 0 0
//0 1 1 1 1 1 1 1 0
//0 1 2 2 2 2 2 1 0
//0 1 2 3 3 3 2 1 0
//0 1 2 3 4 3 2 1 0
//0 1 2 3 3 3 2 1 0
//0 1 2 2 2 2 2 1 0
//0 1 1 1 1 1 1 1 0
//0 0 0 0 0 0 0 0 0
public class Ques9 {
    public static void main(String[] args) {
        int N = 4;
        int n = N*2;
        for (int row = 0; row <=n; row++){
            for (int col = 0; col <=n; col++){
                int atEveryIndex = Math.min(Math.min(row, col) , Math.min(n - row, n - col));
                System.out.print(atEveryIndex + " ");
            }
            System.out.println(" ");
        }
    }
}
