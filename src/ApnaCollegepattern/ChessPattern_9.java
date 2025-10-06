package ApnaCollegepattern;

public class ChessPattern_9 {
    public static void main(String[] args) {
        int n = 3;
        int m = 7;

        for(int row=1; row<=n; row++){
            for (int col = 1; col <=m ; col++) {
                if((row+col) % 2 == 0){
                    System.out.print("*");
                }
                else {
                    System.out.print(".");
                }
            }
            System.out.println();
        }
    }
}
