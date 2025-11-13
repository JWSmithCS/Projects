   import java.util.ArrayList;
   import java.util.Random;
import java.util.Scanner;
public class ProblemSet3{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter today's day with sunday = 0:");
        Double answer = in.nextDouble();
        System.out.println("Enter days elapsed:");
        Double elapsed = in.nextDouble();
        Double future = (elapsed + answer)%7;
        System.out.println(future);
        String day = ("Nohing");
        String futureday = ("Nothing");

        if (answer == 0){
            day = ("Sunday");
        } else if (answer == 1){
            day = ("Monday");
        } else if (answer == 2){
            day = ("Tuesday");
        } else if (answer == 3){
            day = ("Wensday");
        } else if (answer == 4){
            day = ("Thursday");
        } else if (answer == 5){
            day = ("Friday");
        } else if (answer == 6){
            day = ("Saterday");
        }
        if (future == 0){
            futureday = ("Sunday");
        } else if (future == 1){
            futureday = ("Monday");
        } else if (future == 2){
            futureday = ("Tuesday");
        } else if (future == 3){
            futureday = ("Wensday");
        } else if (future == 4){
            futureday = ("Thursday");
        } else if (future == 5){
            futureday = ("Friday");
        } else if (future == 6){
            futureday = ("Saterday");
        }
        System.out.println("Today is "+day+" and the future day is "+futureday);




        ////////////////////////Problem 2//////////////////////////
        



        System.out.println("Enter num1:");
        int int1 = in.nextInt();
        System.out.println("Enter num2:");
        int int2 = in.nextInt();
        System.out.println("Enter num3:");
        int int3 = in.nextInt();
        if (int1 > int2) {
            System.out.println(int2+","+int1+","+int3);
        } else {
            System.out.println(int1+","+int2+","+int3);
        }

        ////////////////////////poblem 3////////////////////////
        System.out.println("Input a 3 digit number please:");
        int firstnum = in.nextInt();
        int processednum = firstnum%10;
        int process2 = processednum*firstnum;
        int lastnum = process2/processednum;
        System.out.println(firstnum);
        System.out.println(processednum);
        System.out.println(process2);
        System.out.println(lastnum);
        //////////////////////problem 4/////////////////////
        Random random = new Random();
        System.out.println("Input rock(1) paper(2) sciccors(3)");
        int userinput = in.nextInt();
        int randomNumber = random.nextInt(3) + 1;
        if(userinput == 1 && randomNumber == 1){
           System.out.println("Its a draw you guessed rock and the computer guessed rock");
        } else if (userinput == 2 && randomNumber == 2){
           System.out.println("Its a draw you guessed paper and the computer guessed paper");
        } else if (userinput == 3 && randomNumber == 3){
           System.out.println("Its a draw you guessed sciccors and the computer guessed sciccors");
        } else if (userinput == 1 && randomNumber == 2){
           System.out.println("The computer Wins you guessed rock and the computer guessed paper");
        } else if (userinput == 1 && randomNumber == 3){
           System.out.println("You win you guessed rock and the computer guessed sciccors");
        } else if (userinput == 2 && randomNumber == 1){
           System.out.println("You win you guessed paper and the computer guessed rock");
        } else if (userinput == 2 && randomNumber == 3){
           System.out.println("The computer wins you guessed paper and the computer guessed sciccors");
        } else if (userinput == 3 && randomNumber == 1){
           System.out.println("The computer wins you guessed sciccors and the computer guessed rock");
        } else if (userinput == 3 && randomNumber == 2){
          System.out.println("You win you guessed sciccors and the computer guessed paper");
        } else {
            System.out.println("Invalid Input needs to be 1,2,3");
        }
        in.close();

        ////////////problem 5/////////////
    
        // from notes
        String[] ranks = {"2","3","4","5","6","7","8","9","10","Jack","Queen","King","Ace"};
        String[] suits = {"Hearts","Diamonds","Clubs","Spades"};
        ArrayList<String> deck = new ArrayList<>();

        for (String suit : suits) {
            for (String rank : ranks) {
                deck.add(rank + " of " + suit);
            }
        }

        
        
        int index = random.nextInt(deck.size());
        String randomCard = deck.get(index);

        System.out.println("Your random card is: " + randomCard);
    
    

    }
}