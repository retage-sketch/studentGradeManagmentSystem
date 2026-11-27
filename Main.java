import java.util.Arrays;
import java.util.Scanner;

public class Main {

   static void ShowAllNames(String arr[]){
        for (int i = 0; i < 5; i++) {
            System.out.println(arr[i]);
        }
    }
   static void ShowAllgrades(int arr[][]){


        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 6; j++) {
                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }
    }
    static void searchStudent(String target,String name[]) {
        boolean found = false;

        for (int i = 0; i < 5; i++) {
            if (target.equals(name[i])) {
                System.out.println(name[i]);
                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("Not found");
        }
    }

    static double[] average(int arr[][]) {
        double average[] = new double[5];
        for (int j = 1; j <= 5; j++) {

        int sum = 0;

        for (int i = 0; i < 3; i++) {
            sum += arr[i][j];
        }

        average[j - 1] = sum / 3.0;
    }
        return average ;
   }






    public static void main(String[] args) {

Scanner s = new Scanner(System.in);
String Names[] = new String[5] ;
int grades[][] = new int[3][6];
grades[0][0]= 01;
grades[1][0]= 02;
grades[2][0]= 03;
boolean grade = false;
int choice;
String target;
double average[]=new double[5];
int count ;


        System.out.println( "please enter the name of the 5 students");
        for (int i =1; i <= 5; i++) {
            System.out.println(" Student " +i);
            Names[i-1] = s.nextLine();
        }// for i

            for (int j = 0; j < 5 ; j++) {
                System.out.println("please enter the grades of student " + (j+1));
                for (int k = 0; k < 3; k++) {

                do {
                    if (grade == true)
                        System.out.println("Invalid grade");
                    grade = true;
                    System.out.println("grade of subject " + (k+1));
                    grades[k][j+1]= s.nextInt();
                } while (grades[k][j+1]> 100 || grades[k][j+1]< 0);
                grade = false;
            } // for k
            } //for j



          do {
              System.out.println("1. Show All Students names.\n" +
                      "2. Show all Students grades in each subject.\n" +
                      "3. Search Student by name.\n" +
                      "4. Count Passed Students\n" +
                      "0. Exit");
              System.out.println("choose number");
              choice = s.nextInt();
              switch (choice) {
                  case 1:
                      ShowAllNames(Names);
                      break;
                  case 2:
                      ShowAllgrades(grades);
                      break;
                  case 3:
                      s.nextLine();
                      System.out.println("enter the name ");
                      target = s.nextLine();
                      searchStudent(target, Names);
                      break;
                  case 4:
                      count=0;
                      average = average(grades);
                      for (int i = 0; i < 5; i++) {

                          if (average[i] >= 50)
                              count++;
                      }
                      System.out.println("numer of passed students = " + count);
                      break;
                  case 0:
                      System.out.println("goodbye");
                      break;
                  default:
                      System.out.println("invalid choice ");


              }

          } while(choice !=0);
          s.close();




















    }// main
}// main