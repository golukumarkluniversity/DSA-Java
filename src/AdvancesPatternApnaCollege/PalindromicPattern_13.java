package AdvancesPatternApnaCollege;

public class PalindromicPattern_13 {
    public static void main(String[] args) {
        int n = 5;

        for(int row=1; row<=n; row++){
            // spaces
            for(int space=0; space<=n-row; space++){
                System.out.print(" ");
            }

            // 1st Part
            for (int col=row; col>=1; col--){
                System.out.print(col);
            }

            // 2nd Part
            for (int col=2; col<=row; col++){
                System.out.print(col);
            }
            System.out.println();
        }
    }
}
