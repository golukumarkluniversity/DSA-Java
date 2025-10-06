package ApnaCollegepattern;

public class HollowRectangle_2 {
    public static void main(String[] args) {
        int n = 5;
        int m = 5;

        // outer loop
        for (int row=1; row<=n; row++){
            // inner loop
            int colrow = n - row;
            for (int space=0; space<=colrow; space++){
                System.out.print("");
            }
            for (int col=1; col<=m; col++){
                if(row==1 || col==1 || row==n || col==m){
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
