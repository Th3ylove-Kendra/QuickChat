import java.util.Scanner;

public class QuickChat1 {
    
    private static String message;
    
    public static void main (String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int maxMessages = 0;
        int sentMessages = 0;
        String[] messages = new String[100];
        
        // Welcome Message
        System.out.println("Welcome to Quickhat");
        
        int option = 0;
        
        // Menu loop
        while(option != 3){
            
            //Display menu
            System.out.println("\nChoose an option:");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            
            // User chooses option
             System.out.println("Enter option:");
             option = input.nextInt();
             input.nextLine();
             
             // Options
             switch (option) {
                 case 1:
                     if (maxMessages == 0) {
                         System.out.print("How many messages would you like to send? ");
                         maxMessages = input.nextInt();
                         input.nextLine();
                     }
                     if (sentMessages >= maxMessages) {
                         System.out.println("Message limit reached");
                         break;
                     }
                      System.out.print("Enter phone number: ");
                      String number = input.nextLine();
                      messages[sentMessages]= message;
                      sentMessages++;
                      
                      //Check number
                      if(number.startsWith("+") && number.length() <= 13) {
                          
                           System.out.println("Cell number captured successfully");
                           
                      } else {
                          
                           System.out.println("Invalid phone number");
                      }
                      
                      //Enter Message
                       System.out.print("Enter your message: ");
                       String message = input.nextLine();
                       //Check message length
                       if(message.length() <= 250) {
                           
                            System.out.println("Message sent successfully");
                       
                       } else {
                           
                            System.out.println("Message exceeds 250 characters");
                      
                       } break;
                 case 2:
                      System.out.println("Coming soon!");
                      break;
                 case 3:
                      System.out.println("Goodbye!");
                      break;          
             }
    }
    }
}