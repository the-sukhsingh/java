
public class Control {

    public static void main(String[] args) {
        
        // Simple For loop
        for (int x = 0; x < 5; x = x + 1) {
            System.out.println("This is x: " + x);
        }


        // Simple while loop
        int i = 0;

        while (i < 5 ) {
            System.out.println("The value of i in while loop is: "+ i);
            i++;
        }

        // Do while loop
        
        do { 
            System.out.println("This will execute at least once.");
        } while (i<5);


        // Nested For loop
        for (int y = 0; y < 2; y++) {
            for (int z = 0; z < 2; z++) {
                System.out.println(y + " + " +  z + "  = " + (y + z));
            }
        }

    }
}


/*
This is x: 0
This is x: 1
This is x: 2
This is x: 3
This is x: 4
The value of i in while loop is: 0
The value of i in while loop is: 1
The value of i in while loop is: 2
The value of i in while loop is: 3
The value of i in while loop is: 4
This will execute at least once.
0 + 0  = 0
0 + 1  = 1
1 + 0  = 1
1 + 1  = 2
*/