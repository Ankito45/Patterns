package Placements;

public class Pattern16 {
    public static void main(String[] args){
            pattern(5);
    }
    static void pattern(int n){
        // INCREASING TRIANGLE
//        for(int i=0;i<n;i++){
//            for(int j=0;j<i;j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
        //DECREASING TRIANGLE
//        for(int i=0;i<n;i++){
//            for(int j=i;j<n;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//        RIGHT ANGLE - DECREASING TRIANGLE
//        for(int i=0;i<n;i++){
//            for(int j=0;j<i;j++){
//                System.out.print("  ");
//            }
//            for(int j=i;j<n;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//      RIGHT ANGLE - INCREASING TRIANGLE
        for(int i=1;i<=n;i++){
            for(int j=i;j<=n;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
