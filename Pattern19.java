package Placements;
// DIAMOND PATTERN
public class Pattern19 {
    public static void main(String[] args) {
        pattern(5);
    }

   static void pattern(int n) {
       for(int i=1;i<=n;i++){
           for (int j=i;j<=n;j++) {
               System.out.print("   ");
           }
           for(int j=1;j<i;j++){  // we will print the row only one time instead of 2 times
               System.out.print("* ");
           }
           for(int j=1;j<=i;j++){
               System.out.print("* ");
           }
           System.out.println();
       }
       for(int i=1;i<=n;i++){
           for (int j=1;j<=i;j++) {
               System.out.print("   ");
           }
           for(int j=i;j<n;j++){  // we will print the row only one time instead of 2 times
               System.out.print("* ");
           }
           for(int j=i;j<=n;j++){
               System.out.print("* ");
           }
           System.out.println();
       }
    }
}
