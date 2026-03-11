

public class Exercicio9 {
   public static void main(String[] var0) {
      for(int var1 = 1; var1 <= 100; ++var1) {
         System.out.print(var1 + " Java ");

         for(int var2 = 1; var2 <= var1; ++var2) {
            System.out.print(var1 == 1 ? "atrapalha " : "atrapalham ");
         }

         System.out.println("muita gente");
      }
   }
}