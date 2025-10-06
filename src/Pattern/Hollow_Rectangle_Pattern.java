package Pattern;

public class Hollow_Rectangle_Pattern {
    public static void main(String[] args) {
        int n = 4;

        for(int row=1; row<=n; row++){
            for (int col=1; col<=n; col++){
                if(row ==1 || col==1){
                    System.out.print("*");
                }
                else if(row==4) {
                    System.out.print("*");
                }
                else if(col==4){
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
