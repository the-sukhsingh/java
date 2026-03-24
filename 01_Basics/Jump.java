public class Jump {
   public static void main(String[] args) {
       boolean t = true;
       first: {
        second: {
            third:{
                System.out.println("Before break");
                if (t) break second;
                
                System.out.println(".(wont execute)");
            }   
            System.out.println(".(not block)");
        }
        System.err.println("(1st block)");

       }
   } 
}
