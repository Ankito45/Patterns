package Placements;
//BUTTERFLY PATTERN
public class Pattern20 {
    public static void main(String[] args) {
        pattern(5);
    }
    static void pattern(int n) {
        //ONE REVERSE TRIANGLE AND ONE RIGHT ANGLE TRIANGLE
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            for(int j=i;j<n;j++){
                System.out.print("  ");
            }
            for(int j=i;j<n;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        // FULL REVERSE - ONE REVERSE TRIANGLE AND ONE RIGHT ANGLE TRIANGLE
        for(int i=1;i<=n;i++){
            for(int j=i;j<=n;j++){
                System.out.print("* ");
            }
            for(int j=1;j<i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<i;j++){
                System.out.print("  ");
            }
            for(int j=i;j<=n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
