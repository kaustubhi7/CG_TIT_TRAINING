import java.util.Scanner;
public class CGDay3Q11 {
    static void standings(int s1, int s2, int s3){
        double percentage = (s1+s2+s3)/3.0;
        double score = percentage/10.0;
        String standing;
        if(s1<40 || s2 < 40 || s3 < 40){
            standing = "fail";
        }
        else if(score >= 8.5 && s1 >= 50 && s2 >=50 && s3 >= 50){
            standing = "1st division n distinction";
        }
        else if(score >= 6.0){
            standing = "1st division";
        }
        else if(score >= 4.0){
            standing = "pass";
        }
        else{
            standing = "fail";
        }
        System.out.println("percentage" + percentage);
        System.out.println("score" + score);
        System.out.println("standing" + standing);
        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("sccore of 1st sub");
        int s1 = sc.nextInt();
        System.out.println("sccore of 2st sub");
        int s2 = sc.nextInt();
        System.out.println("sccore of 3st sub");
        int s3 = sc.nextInt();
        standings(s1, s2, s3);
        
    }
}

