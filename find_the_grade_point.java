import java.util.Scanner;
public class find_the_grade_point{
    public static void main(String[]args){
    Scanner input = new Scanner (System.in);
    
    System.out.println("Please Type Integers Number..");
    
    System.out.println("Your Subject Mark:");
    int number= input.nextInt();
    
     if (number >= 90 && number <= 100){
        System.out.println("Your Subject Grade Point Is: A+");
    } else if (number >= 80){
        System.out.println("Your Subject Grade Point Is: A");
    } else if (number >= 70){
        System.out.println("Your Subject Grade Point Is: A");
    } else if (number >= 60){
        System.out.println("Your Subject Grade Point Is: A-");
    } else if (number >= 50){
        System.out.println("Your Subject Grade Point Is: B");
    } else if (number >= 40){
        System.out.println("Your Subject Grade Point Is: C");
    } else if (number >= 23 && number <= 30){
        System.out.println("Your Subject Grade Point Is: D");
    } else {
        System.out.println("You Failed This Subject!");
    }
    input.close();
  }
}