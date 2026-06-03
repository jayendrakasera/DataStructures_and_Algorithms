package PatternQuestions;
// *
//**
//***
//****
//*****
public class Ques1 {
    public static void main(String[] args) {
        for (int row =1; row<=5; row++){
            for (int col=1; col<=row; col++){
                String star = "* ";
                System.out.print(star);
            }
            System.out.println(" ");
        }
    }
}
