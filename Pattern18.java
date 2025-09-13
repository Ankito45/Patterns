package Placements;
// TRIANGLE UPRIGHT
class Pattern18 {
    public static void main(String[] args){
        int n = 5;
        for(int i=1;i<=n;i++){
            for (int j=i;j<=n;j++) {
                System.out.print("  ");
            }
            for(int j=1;j<i;j++){  // we will print the row only one time instead of 2 times
                System.out.print("* ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}