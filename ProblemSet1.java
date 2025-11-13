import java.util.Scanner;

public class ProblemSet1 {

    public static void main(String[] args){
        Scanner ui = new Scanner(System.in);
        System.out.println("Whats Your name");
        String money = ui.nextLine();
        System.out.println("Hello, "+money+"! Welcome to the program!");



        System.out.println("Input a number");
        int input1 = ui.nextInt();
        System.out.println("Input a second number");
        int input2 = ui.nextInt();
        int sum = input1 + input2;
        System.out.println("the sum is " + sum);


        
        System.out.println("Input a temprature in ferineheit");
        int input3 = ui.nextInt();
        double sum2 = ((input3 - 32)*5)/9;
        System.out.println(sum2);



        System.out.println("Miles to Kilometers input miles: ");
        int input4 = ui.nextInt();
        double sum3 = (input4 * 1.6);
        System.out.println(sum3);
        



        System.out.println("\tJ\nJ  aaa\tv\tvaaa\nJ  J  aa\tv v\ta a\nJ   aaaa\tv\taaaa\n");


        ui.nextLine();
        System.out.println("Please Enter Your First Name:");
        String input5 = ui.nextLine();
        System.out.println("Please Enter Your Last Name:");
        String input6 = ui.nextLine();
        System.out.println("Please Enter Your Steert address:");
        String input7 = ui.nextLine();
        System.out.println("Please Enter Your City:");
        String input8 = ui.nextLine();
        System.out.println("Please Enter Your State in 2 letters:");
        String input9 = ui.nextLine();
        System.out.println("Please Enter Your zip:");
        int input10 = ui.nextInt();
        System.out.println("Please Enter Your amount owed:");
        int input11 = ui.nextInt();
        System.out.println("Please Enter Your payment amount:");
        int input12 = ui.nextInt();
        System.out.println("Please Enter Your payment date:");
        String input13 = ui.nextLine();
        System.out.println("End of thinging:");
        String input14 = ui.nextLine();

        System.out.println("========================================================================================================================================\n\n");
        System.out.println("\tName\t\t\taddress\t\t\tPayment Info\n");
        System.out.println("   Last   First   AdressLine   City,State    zip   Amount Owed   Payment Amt   Payment Date\n");
        System.out.println("========================================================================================================================================\n\n");
        System.out.println("   " + input6 + "   " +"Jarred   "+input7 +"   "+input8+","+input9+"    "+input10+"   "+input11+"   "+input12+"   "+input13);










        ui.close();


    }
}