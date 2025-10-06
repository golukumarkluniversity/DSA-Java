package Pattern;

public class butterfly_baby_pattern {
    public static void main(String[] args) {
        int n = 5;

        for(int i=1; i<=n; i++){           // 1st part
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            int colrow= 2 * (n-i);           // spaces
            for(int space=1; space<=colrow; space++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=n-1; i>=1; i--){          // 2nd Part
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            int colrow = 2 * (n-i);
            for(int space=1; space<=colrow; space++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
