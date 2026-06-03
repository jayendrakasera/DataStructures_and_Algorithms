package PatternQuestions;

//   *
//  * *
// * * *
//* * * *
// * * *
//  * *
//   *
public class Ques6 {
    public static void main(String[] args) {
        int n = 5;
        for (int row =1; row<=2 * n; row++){
            int TotalColsInRow = row > n ? 2 * n - row : row;

            int noOfSpaces = n - TotalColsInRow;
            for (int s = 0; s< noOfSpaces; s++){
                System.out.print(" ");
            }
            for (int col=1; col< TotalColsInRow; col++){
                String star = "* ";
                System.out.print(star);
            }
            System.out.println(" ");
        }
    }
}
