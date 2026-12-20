import java.util.Scanner;
public class CGDay2Q8 {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("zone1 points");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();
        System.out.println("zone2 points");
        int x3 = sc.nextInt();
        int y3 = sc.nextInt();
        int x4 = sc.nextInt();
        int y4 = sc.nextInt();
        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);
        if(width>0 && height>0){
            int area = width * height;
            System.out.println("zone overlap yes" + area);
        }
        else{
            System.out.println("zone overlap no");
        }
    }
}
