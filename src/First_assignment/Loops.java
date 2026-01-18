package First_assignment;

import java.util.Scanner;

public class Loops {
     public static void main(String[] args) {

     //1- print numbers 1 to 10 using a loop

         for (int i =1; i<=10; i++){
             System.out.println(i);
         }
         /// /////////////////////////////////////////
         //2- use if to check if a number is even or odd
Scanner input = new Scanner(System.in);
         System.out.println("Please enter a number to check even or odd");
         int number= input.nextInt();
         if (number %2 ==0){
             System.out.println("The Number is even");
         }else{
             System.out.println("The Number is odd");
         }
         ////////////////////////////////////////////
         //3- use switch to diply the name of the day

         System.out.println("Please enter the number of the day");
         int numberofday = input.nextInt();
         switch (numberofday){
             case 1:
                 System.out.println("The Day is Saturday");
                     break;
             case 2:
                 System.out.println("The Day is Sunday");
                     break;
             case 3:
                 System.out.println("The Day is Monday");
                     break;
             case 4:
                 System.out.println("The Day is Tuesday");
                     break;
             case 5:
                 System.out.println("The Day is Wednesday");
                      break;
             case 6:
                 System.out.println("The Day is Thursday");
                      break;
             case 7:
                 System.out.println("The Day is Friday");
                      break;
             default:
                 System.out.println("Invalid Input");
         }
         ////////////////////////////////////////////////
         // 4- print multiplication table (1 to 10) for

         for (int x =1; x<=10; x++){
             for (int y=1; y<=12; y++){
                 System.out.println(x+" * " +y +" = "+ x*y);
             }

         }
         ///////////////////////////////////////////////
         // 5-count Digits in a number while
         System.out.println("Please enter Numbers to count");
         int num = input.nextInt();
         int count =0;
         while (num !=0){
             num/=10;
             count++;
         }
         if (count ==1){
             System.out.println(" You entered "+count+ " Number");
         }else {
             System.out.println(" You entered " + count + " Numbers");
         }
         ////////////////////////////////////////////
         // 6- reverse a number while

         System.out.println("Please enter Numbers to reverse");
         int no = input.nextInt();
         int reverse =0;
         while (no!=0){
             int digit = no %10;
             reverse = reverse *10 + digit;
             no /=10;
         }
         System.out.println("Your reversed numbers is: "+ reverse);



     }
}