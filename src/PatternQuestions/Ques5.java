package PatternQuestions;

//        *
//        * *
//        * * *
//        * * * *
//        * * * * *
//        * * * *
//        * * *
//        * *
//        *
public class Ques5 {
    public static void main(String[] args) {
        int n = 5;
        for (int row =0; row<2 * n; row++){
            int TotalColsInRow = row > n ? 2 * n - row : row;
            for (int col=0; col< TotalColsInRow; col++){
                System.out.print("* ");
            }
            System.out.println(" ");
        }
    }
}
