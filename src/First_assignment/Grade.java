package First_assignment;

import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {

   Scanner input = new Scanner(System.in);
         System.out.println("Please enter The Numbers of Students");
         int numbersOfStudents = input.nextInt();
         input.nextLine();
         for (int i=1; i<=numbersOfStudents;i++){
             System.out.println("Please enter The Name of The Student Number "+i);
             String name = input.nextLine();
             System.out.println("Please enter score 1: ");
             double score1 = input.nextDouble();
             System.out.println("Please enter score 2: ");
             double score2 = input.nextDouble();
             System.out.println("Please enter score 3: ");
             double score3 = input.nextDouble();
             input.nextLine();
             double average = calcAverage(score1,score2,score3);
             char grade = getGrade(average);
             System.out.println("Name: "+name);
             System.out.println("Average: "+average);
             System.out.println("Grade: "+grade);
         }


    }

    public static double calcAverage(double x, double y, double z){

        return (x+y+z)/3;
    }
    public static char getGrade(double avg){
        if (avg>=85)
            return 'A';
        else if (avg>=70)
            return 'B';
        else if (avg>=50)
            return 'C';
        else
            return 'F';

    }

}
