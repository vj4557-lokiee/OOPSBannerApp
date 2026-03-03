/**
 * UC3: String.join() Method Approach for OOPS Banner
 * This class demonstrates printing the "OOPS" banner using String.join() method
 * for more efficient memory usage compared to string concatenation with + operator.
 * 
 * @author Siva Sidvi Memidala
 * @version 1.0
 */
public class UC3BannerApp {
    
    public static void main(String[] args) {
        // Print the O character pattern using String.join()
        System.out.println(String.join("", "*", "***", "*"));
        System.out.println(String.join("", "*", " ", "*"));
        System.out.println(String.join("", "*", " ", "*"));
        System.out.println(String.join("", "*", "***", "*"));
        System.out.println("");
        
        // Print the O character pattern (second O)
        System.out.println(String.join("", "*", "***", "*"));
        System.out.println(String.join("", "*", " ", "*"));
        System.out.println(String.join("", "*", " ", "*"));
        System.out.println(String.join("", "*", "***", "*"));
        System.out.println("");
        
        // Print the P character pattern
        System.out.println(String.join("", "*", "***", "*"));
        System.out.println(String.join("", "*", "*", " ", "*"));
        System.out.println(String.join("", "*", "***", "*"));
        System.out.println(String.join("", "*", "*", " ", " "));
        System.out.println(String.join("", "*", "***", "*"));
        System.out.println("");
        
        // Print the S character pattern
        System.out.println(String.join("", "*", "*", "*", "*"));
        System.out.println(String.join("", "*", " ", "*", " "));
        System.out.println(String.join("", "*", " ", "*", " "));
        System.out.println(String.join("", "*", "*", "*", "*"));
    }
}
