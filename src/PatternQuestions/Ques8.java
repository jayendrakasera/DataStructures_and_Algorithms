package PatternQuestions;

//   1
//  212
// 32123
//4321234
// 32123
//  212
//   1
public class Ques8 {
    public static void main(String[] args) {
        int n= 4;
        for (int row = 1; row<=2*n; row++){
            int NoOfColsInRow = row > n ? 2 * n - row : row;
            for (int space = 1; space <= n-NoOfColsInRow; space++){
                System.out.print(" ");
            }
            for (int col = NoOfColsInRow; col>=1; col--){
                System.out.print(col);
            }
            for (int col = 2; col<= NoOfColsInRow; col++){
                System.out.print(col);
            }
            System.out.println(" ");
        }
    }
}
