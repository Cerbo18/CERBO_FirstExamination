
package cerbo_firstexamination;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CERBO_FirstExamination {
       
    public static void main(String[] args) {
        ArrayList<Students> List = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        while(choice!=4){                   
            try{                       
                System.out.println("=====Student Enrollment=====\n"
                        + "[1] Add Student\n"
                        + "[2] Remove Student\n"
                        + "[3] View Student List\n"
                        + "[4] Exit");
                choice = sc.nextInt();
                sc.nextLine();

                    switch(choice){

                    //Add    
                    case 1: 
                        try{
                            System.out.println("ADD STUDENT");
                            System.out.print("Enter Name: ");
                            String Name = sc.nextLine();
                            System.out.print("Enter Address: ");
                            String Address = sc.nextLine();
                            System.out.print("Enter Gender(Male/Female): ");
                            String gender = sc.nextLine();
                            System.out.print("Enter Grade Level: ");
                            int gradeLevel = sc.nextInt();
                            while(gradeLevel>12||gradeLevel<0){
                                System.out.print("Enter Grade Level(1-12): ");
                                gradeLevel = sc.nextInt();
                            }
                            sc.nextLine();
                            System.out.print("Enter GWA: ");
                            float GWA = sc.nextFloat();
                            while(GWA>100||GWA<0){
                                System.out.print("Enter GWA(0-100): ");
                                GWA = sc.nextFloat();
                            }
                            sc.nextLine();

                            //Instantiate the created student object
                            Students student = new Students(Name, Address, gradeLevel, GWA,gender);
                            List.add(student);
                        }catch(InputMismatchException e){
                            System.out.println("Please enter valid values");
                            sc.nextLine();
                        }                    
                        break; 

                    //Remove    
                    case 2: 
                        if(List.isEmpty()){
                            System.out.println("No students to Remove");
                        }
                        else{

                            //Display the names only for reference
                            for(int i = 0; i < List.size(); i++){
                                System.out.println((i+1) + ". " + List.get(i).name);
                            }

                            System.out.println("Choose which to remove: ");
                            int remove = sc.nextInt();

                            if(remove < 1 || remove > List.size()){
                                System.out.println("Invalid Student Number");
                            }
                            else{
                                List.remove(remove-1);
                                System.out.println("Removed student #" + remove);
                            }
                        }
                        break;

                    //Display the List of Students   
                    case 3:
                        if(List.isEmpty()){
                            System.out.println("NO STUDENTS");
                        }else{
                            for(int i = 0; i < List.size(); i++){
                                System.out.println(List.get(i).toString());
                            }
                        }
                        break;
    
                    //Exit
                    case 4: System.out.println("EXIT");return;
                    }    
            }catch(InputMismatchException e){
                System.out.println("Enter a number of choice");
                sc.nextLine();
            }  
        }       
    }    
}
