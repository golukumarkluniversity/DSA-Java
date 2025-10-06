package ApnaCollegepattern;

public class InvertedHalfPyramidBy180_5 {
    public static void main(String[] args) {
        int n =4;

        for(int row=1; row<=n; row++){
            int colrow = n-row;
            for (int space=0; space<colrow; space++){
                System.out.print(" ");
            }
            for (int col=1; col<=row; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
