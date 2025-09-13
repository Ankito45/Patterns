package Placements;

public class Pattern4 {
    public static void main(String[] args) {
        int n = 4;
        int m = 5;

        for(int i=1;i<=n;i++){
            for(int j=i;j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
