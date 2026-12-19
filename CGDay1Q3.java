import java.util.Scanner;
public class CGDay1Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter day");
        int day = sc.nextInt();
        System.out.println("enter month");
        int month = sc.nextInt();
        System.out.println("enter year");
        int year = sc.nextInt();
        int maxdays = 0;
        if(month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12){
            maxdays = 31;
        }
        else if(month == 4 || month == 6 || month == 9 || month == 11){
            maxdays = 30;
        }
        else if(month == 2){
            if(year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)){
                maxdays = 29;
            }
            else{
                maxdays = 28;
            }
        }
        else{
            System.out.println("invalid month");
            return;
        }
        if(day < 1 || day > maxdays){
            System.out.println("invalid date");
            return;
        }
        if(day < maxdays){
            day++;
        }
        else{
            day = 1;
            if(month == 12){
                month = 1;
                year++;
            }
            else{
                month++;
            }
        }
        System.out.println("next date : " + day + "-" + month + "-" + year);
    }
}

