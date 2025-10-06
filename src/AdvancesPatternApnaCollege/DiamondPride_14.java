package AdvancesPatternApnaCollege;

public class DiamondPride_14 {
    public static void main(String[] args) {
        int n=4;

        // upper half
        for (int row=1; row<=n; row++){
            // for spaces
            for (int space=0; space<=n-row; space++){
                System.out.print(" ");
            }
            // for stars
            int colrow= 2 * row-1;
            for (int col=1; col<=colrow; col++){
                System.out.print("*");
            }
            System.out.println();
        }

        // lower half
        for (int row=n; row>=1; row--){
            // for spaces
            for (int space=0; space<=n-row; space++){
                System.out.print(" ");
            }
            // for stars
            int colrow= 2 * row-1;
            for (int col=1; col<=colrow; col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
