package Functions;

import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
//        fun();
//        multiple(2, 3, "Kunal", "Rahul", "vvmmsk");
          demo(2);
    }

    static void demo(int ...v){
        System.out.println(Arrays.toString(v));
    }

    static void demo(String ...v){
        System.out.println(Arrays.toString(v));
    }



    static void multiple(int a, int b, String  ...v){
        System.out.println(a+ " " + b+ " " + "Kunal");
    }

    static void fun(int ...v){
        System.out.println(Arrays.toString(v));
    }
}
