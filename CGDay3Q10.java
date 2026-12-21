import java.util.Scanner;
public class CGDay3Q10 {
   public CGDay3Q10() {
   }

   static void standings(int var0, int var1, int var2) {
      double var3 = (double)(var0 + var1 + var2) / (double)3.0F;
      double var5 = var3 / (double)10.0F;
      String var7;
      if (var0 >= 40 && var1 >= 40 && var2 >= 40) {
         if (var5 >= (double)8.5F && var0 >= 50 && var1 >= 50 && var2 >= 50) {
            var7 = "1st division n distinction";
         } else if (var5 >= (double)6.0F) {
            var7 = "1st division";
         } else if (var5 >= (double)4.0F) {
            var7 = "pass";
         } else {
            var7 = "fail";
         }
      } else {
         var7 = "fail";
      }

      System.out.println("percentage" + var3);
      System.out.println("score" + var5);
      System.out.println("standing" + var7);
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.println("sccore of 1st sub");
      int var2 = var1.nextInt();
      System.out.println("sccore of 2st sub");
      int var3 = var1.nextInt();
      System.out.println("sccore of 3st sub");
      int var4 = var1.nextInt();
      standings(var2, var3, var4);
   }
}
