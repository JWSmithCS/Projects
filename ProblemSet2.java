import java.util.Scanner;
import static java.lang.Math.*;
public class ProblemSet2 {
    public static void main(String[] args){
        Scanner ui = new Scanner(System.in);
        //point 1
        System.out.println("Enter Cordinate x1:");
        double x1 = ui.nextDouble();
        System.out.println("Enter Cordinate y1:");
        double y1 = ui.nextDouble();
        //point 2
        System.out.println("Enter Cordinate x2:");
        double x2 = ui.nextDouble();
        System.out.println("Enter Cordinate y2:");
        double y2 = ui.nextDouble();
        //point 3
        System.out.println("Enter Cordinate x3:");
        double x3 = ui.nextDouble();
        System.out.println("Enter Cordinate y3:");
        double y3 = ui.nextDouble();
        // findes each sides and then the area
        double side1 = Math.sqrt(Math.pow((x2-x1),2) + Math.pow((y2-y1),2));
        double side2 = Math.sqrt(Math.pow((x3-x2),2) + Math.pow((y3-y2),2));
        double side3 = Math.sqrt(Math.pow((x3-x1),2) + Math.pow((y3-y1),2));
        double s = ((side1+side2+side3)/2);
        double area = Math.sqrt(s*((s-side1)*(s-side2)*(s-side3)));
        System.out.println("The area of the triangle is: "+area);


        double m1a = ((0 + 2)/2); double m1b = ((0 + 1)/2);
        double m2a = ((1 + 4)/2); double m2b = ((4 + 2)/2);
        double m3a = ((2 + 6)/2); double m3b = ((7 + 3)/2);
        double m4a = ((3 + 10)/2); double m4b = ((9 + 5)/2);
        double m5a = ((4 + 12)/2); double m5b = ((11 + 7)/2);
        System.out.println("(0, 0)   (2, 1)   ("+m1a+", "+m1b+")\n(1, 4)   (4, 2)   ("+m2a+", "+m2b+")\n(2, 7)   (6, 3)   ("+m3a+", "+m3b+")\n(3, 9)   (10, 5)  ("+m4a+", "+m4b+")\n(4, 11)  (12, 7)  ("+m5a+", "+m5b+")");


        System.out.println("Enter minutes:");
        int minutes = ui.nextInt();

        
        int year = minutes / 525600;
        int rminutes = minutes % 525600;
        int day = rminutes / 1440;

        System.out.println(minutes + " min is " + year + " years and " + day + " days");

        System.out.println("Enter length of sides and height of an equlateral triangle:");
        double length = ui.nextDouble();

        double areatri = (Math.pow(length,2) * ((Math.sqrt(3))/4));
        double volume = length * areatri;
        System.out.println("The area is: "+area);
        System.out.println("The volume is: "+volume);

    }
}
