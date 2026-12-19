import java.util.Scanner;
public class CGDay1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    double income = sc.nextDouble();
    double tax = 0;
    if(income <= 300000){
        tax = 0;
    }
    else if(income <= 70000){
        tax = (income - 300000)*5/100;
    }
    else if(income <=1200000){
        tax = 20000 + (income -700000)*10/100;
    }
    else{
        tax = 70000 + (income - 1200000)*15/100;
    }
    double cess = tax*4/100;
    double total = tax + cess;
    double netincome = income - total;
    System.out.println("base tax: rs"+tax);
    System.out.println("cess: rs"+cess);
    System.out.println("total: rs"+total);
    System.out.println("net take : rs"+netincome);
    }
}
