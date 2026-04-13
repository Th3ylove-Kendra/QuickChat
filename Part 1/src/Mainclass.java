import java.util.Scanner;
public class Mainclass {
    
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        String user, pass;
        
        while(true){
        System.out.print("Enter username: ");
        user = console.nextLine();
        
        System.out.print("Enter password: ");
        pass = console.nextLine();
        
        if(user.equals("Ken_7") && pass.equals("glitt3rSparkles#")){
            System.out.print("Welcome Kendra Staebler,it is great to see you.");
            break;
        } else{
            System.out.print("Username or Password incorrect");
        }
    }
        while(true) {
          System.out.println("Enter phone number (or type 0 to exit): ");
          String phone = console.nextLine();
          
          if(phone.equals("0")) {
              System.out.println("Goodbye");
              console.close();
              break;
          }
          
          String result =PhoneNumber.checkNumber(phone);
          System.out.println(result + "\n");
        }
    }
}
        

class PhoneNumber {
    private static final String VALID_PATTERN = "(\\+27|0)\\d{8}";
    private static final String VALID_MESSAGE = "Valid Phone Number";
    private static final String INVALID_MESSAGE = "Invalid Phone Number";
    
    public static String checkNumber(String phone){
        if (phone.matches(VALID_PATTERN)) {
            return VALID_MESSAGE;
        } else {
            return INVALID_MESSAGE;
        }
    }
}

   