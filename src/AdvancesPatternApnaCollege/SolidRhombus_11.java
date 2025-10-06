package AdvancesPatternApnaCollege;

public class SolidRhombus_11 {
    public static void main(String[] args) {
        int n = 5;

        for(int row=1; row<=n; row++){
            // spaces
            int colrow = n-row;
            for (int space=0; space<colrow; space++){
                System.out.print(" ");
            }
            for(int col=1; col<=n; col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
