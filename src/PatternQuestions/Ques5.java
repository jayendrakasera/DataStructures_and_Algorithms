package PatternQuestions;

//*
//* *
//* * *
//* * * *
//* * *
//* *
//*
public class Ques5 {
    public static void main(String[] args) {
        int n = 5;
        for (int row =1; row<=2 * n; row++){
            int TotalColsInRow = row > n ? 2 * n - row : row;
            for (int col=1; col< TotalColsInRow; col++){
                String star = "* ";
                System.out.print(star);
            }
            System.out.println(" ");
        }
    }
}
