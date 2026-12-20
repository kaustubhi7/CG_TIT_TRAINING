import java.util.Scanner;
public class CGDay2Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("credit");
        int score = sc.nextInt();
        System.out.print("annual income");
        double income = sc.nextDouble();
        System.out.print("debt");
        double debt  = sc.nextDouble();
        if(score<600){
            System.out.println("loan rejected");
        }
        else if(score >= 750 && debt <=40){
            System.out.println("approved (9.0%)");
        }
        else if(score >= 600 && score <= 749 && debt <=35 && income >=400000){
            System.out.println("approved std(11.5%)");
        }
        else{
            System.out.println("manual review");
        }
    }
}
