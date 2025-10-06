package AdvancesPatternApnaCollege;

public class InvertedPyramid {
    public static void main(String[] args) {
        int n = 5;

        for (int row=n; row>=1; row--){
            int colrow = n-row;
            for (int space=0; space<colrow; space++){
                System.out.print(" ");
            }
            for(int col=1; col<=2*row-1; col++){
                System.out.print("*");
            }
            System.out.println();
        }

//        for (int row=1; row<=n; row++){
//            int colrow = n-row;              --> for damru shape
//            for (int space=0; space<colrow; space++){
//                System.out.print(" ");
//            }
//            for(int col=1; col<=2*row-1; col++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }

    }
}
