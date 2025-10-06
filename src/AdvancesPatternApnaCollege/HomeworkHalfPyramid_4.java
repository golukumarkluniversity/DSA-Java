package AdvancesPatternApnaCollege;

public class HomeworkHalfPyramid_4 {
    public static void main(String[] args) {
        int n = 5;

        for (int row=1; row<=n; row++){
            int colrow = n-row;
            for (int space=0; space<=colrow; space++){
                System.out.print(" ");
            }

            for (int col=1; col<=row; col++){
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }
}
