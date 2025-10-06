package Pattern;

public class pattern_6 {
    public static void main(String[] args) {
        int n = 5;

        for (int i=1; i<=n; i++){
            int colrow = n-i;
            for (int space=1; space<=colrow; space++){
                System.out.print(" ");
            }
            for(int j=i; j>=1; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
