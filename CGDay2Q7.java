import java.util.Scanner;
public class CGDay2Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double rate = 0;
        System.out.print("Room(S/D/U)");
        char room = sc.next().charAt(0);
        System.out.print("nights");
        int nights = sc.nextInt();
        System.out.println("Peak season(yes/no)");
        boolean peak = sc.nextBoolean(); 
        System.out.println("Weeekend");
        boolean weekend = sc.nextBoolean();
        System.out.println("Breakfast");
        boolean breakfast = sc.nextBoolean();
        if(room == 'S'){
            rate = 2500;
        }
        else if(room == 'D'){
            rate = 4000;
        }
        else if(room == 'U'){
            rate = 7000;
        }
        else{
            System.out.println("only s/d/u");
        }
        if(peak){
            rate = rate + (rate*0.25);
       }
       if(weekend){
        rate = rate+500;
       }
       if(breakfast){
        rate = rate+350;
       }
       double total = rate*nights;
       System.out.println("nightly rate : RS"+rate);
       System.out.println("night total :RS" +rate);


    }
}
