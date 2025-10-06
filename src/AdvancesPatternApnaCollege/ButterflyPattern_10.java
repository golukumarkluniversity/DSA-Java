package AdvancesPatternApnaCollege;

public class ButterflyPattern_10 {
    public static void main(String[] args) {
        int n = 5;

        // Upper Half
        for(int row=1; row<=n; row++){
            // 1st Part
            for (int col=1; col<=row; col++){
                if(col==1 || col==row || row==1){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }

            // spaces
            int colrow = 2 * (n-row);
            for (int space=1; space<=colrow; space++){
                System.out.print(" ");
            }

            // 2nd Part
            for (int col=1; col<=row; col++){
                if(col==1 || col==row || row==1){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // Lower Half
        for(int row=n; row>=1; row--){
            // 1st Part
            for (int col=1; col<=row; col++){
                if(col==1 || col==row || row==1){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }

            // spaces
            int colrow = 2*(n-row);
            for (int space=1; space<=colrow; space++){
                System.out.print(" ");
            }

            // 2nd Part
            for (int col=1; col<=row; col++){
                if(col==1 || col==row || row==1){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
