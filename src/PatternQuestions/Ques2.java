package PatternQuestions;
// *****
//****
//***
//**
//*
public class Ques2 {
    public static void main(String[] args) {
        for (int row =5; row>=1; row--){
            for (int col=1; col<=row; col++){
                String star = "* ";
                System.out.print(star);
            }
            System.out.println(" ");
        }
    }
}
