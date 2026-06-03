package PatternQuestions;
//1
//1 2
//1 2 3
//1 2 3 4
//1 2 3 4 5
public class Ques4 {
    public static void main(String[] args) {
        for (int row =1; row<=5; row++){
            for (int col=1; col<=row; col++){
                int n = col;
                System.out.print(n + " ");
            }
            System.out.println();
        }
    }
}
