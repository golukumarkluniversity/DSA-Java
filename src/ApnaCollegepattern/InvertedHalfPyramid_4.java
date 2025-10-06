package ApnaCollegepattern;

public class InvertedHalfPyramid_4 {
    public static void main(String[] args) {
        int n = 4;

        // outer loop
        for (int row=1; row<=n; row++){
            // inner loop
            for (int col =row; col<=n; col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
