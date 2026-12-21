import java.util.Scanner;
public class CGDay3Q9 {
    static void modeselection(char season, int roomtemp){
        String seasonname;
        String mode;
        if(season == 'S' || season == 's'){
            seasonname = "Summer";
            if(roomtemp > 28 ){
                mode ="high cool";
            }
            else if(roomtemp >=23 && roomtemp <=28){
                mode = "eco cool";
            }
            else{
                mode = "fan";
            }
        }
        else if(season == 'W' || season == 'w'){
            seasonname = "winter";
            if(roomtemp<16){
                mode = "highheat";
            }
            else if(roomtemp >=16 && roomtemp <= 22){
                mode = "eco heat";
            }
            else{
                mode = "fan only";
            }
        }
        else{
            return;
        }
        System.out.println("Season" +seasonname);
        System.out.println("temp-" +roomtemp);
        System.out.println("mode-"+mode);
        if(mode.equals("high cool")){
            System.out.println("target roomtemp- 22 C");
        }
        else if(mode.equals("eco cool")){
            System.out.println("target roomtemp- 24 C");
        }
        else if(mode.equals("high heat")){
            System.out.println("target roomtemp- 24 C");
        }
        else if(mode.equals("eco heat")){
            System.out.println("target roomtemp- 20 C");
        }
        else{
            System.out.println("normal roomm temp");
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("season S/W");
        char season = sc.next().charAt(0);
        System.out.println("roomtemp -");
        int roomtemp = sc.nextInt();
        modeselection(season, roomtemp);
    }
}
