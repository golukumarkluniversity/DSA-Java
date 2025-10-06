package Functions;

public class Scope {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        String name = "Kunal";

// Note: Anything initialised outside can be used inside but initialised inside cannot be used outside

        {
//            int a = 78; // already initialised outside the block so cannot initialised again

            a = 100;
            System.out.println(a);
            int c = 90;
            name = "Rahul";
            System.out.println(name);
            // value initialized in this block, will remain in block
        }

          int c = 900; // see it can be initialised outside but cannot use it outside
          System.out.println(a);
          System.out.println(name);
//        System.out.println(c); // cannot use outside the block

        // scoping in for loops
        for (int i=0; i<4; i++){
//            System.out.println(i);
            int num = 90;
             a = 10000;

        }
        System.out.println(a);
    }

    static void random(int marks){
        int num = 65;
        System.out.println(num);
        System.out.println(marks);
    }

}

