package Pattern;

public class pattern_7 {
    public static void main(String[] args) {
        int n=5;

        for (int i=n; i>=1; i--){
            int colrow = n-i;
            for (int space=1; space<=colrow; space++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
