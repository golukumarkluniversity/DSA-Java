package Functions;

public class PassingExample {
    public static void main(String[]args){
        String chacha = "Iron Man";
        greet(chacha); // name here-> so name and naam will be pointing to the same object
    }

       static void greet(String naam) { // here will be replaced by naam it is does not
                                       // care about the name only object name defined function as greet()
        System.out.println(naam);

         // here it will came as same but not in array because we are not modifying like array
         // we are just creating an new object (also we cannot modify strings)


    }
}
