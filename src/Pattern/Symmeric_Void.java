package Pattern;

public class Symmeric_Void {
    public static void main(String[] args) {
        int n = 5;

        for(int i=n; i>=1; i--){              // 1st part
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            int colrow = n-i;
            for(int space=1; space<=colrow; space++){
                System.out.print("  ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=1; i<=n; i++){           // 2nd Part
            for (int j=1; j<=i; j++){
                System.out.print("*");
            }
            int colrow=n-i;
            for (int space=1; space<=colrow; space++){
                System.out.print("  ");
            }
            for (int j=i; j>=1; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
