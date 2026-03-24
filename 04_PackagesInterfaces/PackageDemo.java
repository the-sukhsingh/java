// Demonstrating Importing Packages
import mypackage.Protection;

public class PackageDemo {
    public static void main(String[] args) {
        System.out.println("Demonstrating packages and access protection.");
        
        // Using the imported class from mypackage
        Protection ob1 = new Protection();
        
        // Note: We can only access public members of Protection from this outside package
        // System.out.println(ob1.n_pri); // Error: n_pri has private access
        // System.out.println(ob1.n_pro); // Error: n_pro has protected access
        // System.out.println(ob1.n);     // Error: n has default access
        System.out.println("Accessing public member from outside package: " + ob1.n_pub);
    }
}
