package AdvancesPatternApnaCollege;

public class HomeworkInvertedHalfPyramid_5 {
    public static void main(String[] args) {
        int n = 4;

        for (int row=1; row<=n; row++){
            for (int col=row; col<=n; col++){
                System.out.print(row);
            }
            System.out.println();
        }
    }
}
