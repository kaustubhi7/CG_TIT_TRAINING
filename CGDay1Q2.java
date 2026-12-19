import java.util.Scanner;
public class CGDay1Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("zone : ");
        char zone = sc.next().charAt(0);
        System.out.println("weight");
        double weight = sc.nextDouble();
        System.out.println("hazardous or not");
        boolean hazardous = sc.nextBoolean();
        System.out.println("priority or not");
        boolean priority = sc.nextBoolean();
        double rate = 0;

        if(zone == 'N'){
            rate = 12;
        }
        else if(zone == 'S'){
            rate = 15;
        }
        else if(zone == 'W'){
            rate = 14;
        }
        else if(zone == 'E'){
            rate = 18;
        }
        else{
            System.out.println("invalid zone");
            return;
        }
        double base = weight*rate;
        double heavyfee = 0;
        if(weight > 50){
            heavyfee = base*0.1;
        }
        double hazardfee = 0;
        if(hazardous == true){
            hazardfee = 500;
        }

        double total = base + heavyfee +hazardfee;
        if(priority == true){
            total = total *1.25;        
        }

        System.out.println("zone charge" + base);
        System.out.println("heavy charge" + heavyfee);
        System.out.println("heavy fee" + hazardfee);
        System.out.println("zone charge" + total);


    }
}
