package AdvancesPatternApnaCollege;

public class HomeworkHollowButterflyPattern_1 {
    public static void main(String[] args) {
        int n = 5;

        // Upper Half
        for (int row=1; row<=n; row++){
            for (int col=1; col<=row; col++){
                System.out.print("*");
            }
            // Spaces
            int colrow = 2 * (n-row);
            for (int space=0; space<=colrow; space++){
                System.out.print(" ");
            }
            for (int col=1; col<=row; col++){
                System.out.print("*");
            }
            System.out.println();
        }
        // lower half
        for (int row=n; row>=1; row--){
            for (int col=1; col<=row; col++){
                System.out.print("*");
            }
            // Spaces
            int colrow = 2 * (n-row);
            for (int space=1; space<=colrow; space++){
                System.out.print(" ");
            }
            for (int col=2; col<=row; col++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
