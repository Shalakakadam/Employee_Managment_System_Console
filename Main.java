package EmployeeManagementSystem;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        logic service=new logic();


        while(true){
        System.out.println("Welcome to employee management system");
        System.out.println(" *****************************************");
        System.out.println("Please select what you want to do");
        System.out.println(" 1 : Add Employee");
        System.out.println(" 2 : View Employee");
        System.out.println(" 3 : Search Employee by id");
        System.out.println(" 4 : Search Employee by name");
        System.out.println(" 5 : Update Employee");
        System.out.println(" 6 : Delete Employee");
        System.out.println(" 7 : Exit");
        System.out.println("********************************************");

        int choice=sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Please enter id");
                int id=sc.nextInt();
                sc.nextLine();

                System.out.println("Please enter name");
                String name=sc.nextLine();

                System.out.println("Please enter age ");
                int age=sc.nextInt();

                Employee employee=new Employee(id, name, age);
                service.addemployee(employee);

                
                break;
                
            case 2:service.vieweployee();
            break;

            case 3:System.out.println("Please enter id");
              int searchbyidd=sc.nextInt();
              service.searchbyid(searchbyidd);
              break;

            case 4:
              sc.nextLine();
            System.out.println("Please enter name");
            String searchbynamee=sc.nextLine();
            service.searchbyname(searchbynamee);
            break;

            case 5:
              System.out.println("Please enter id");
              int whichid=sc.nextInt();
              sc.nextLine();

              System.out.println("Please enter new name");
              String newname=sc.nextLine();

              System.out.println("Please enter new age");
              int newage=sc.nextInt();

              service.updateemployee(whichid, newname, newage);
              break;


            case 6:System.out.println("Please enter id");
              int deletebyidd=sc.nextInt();
              service.deleteemployee(deletebyidd);
              break;

            case 7:System.out.println("Existing");
             return;
        
            default:
               System.out.println("Invalid Choice");
        }
    } 
 }
}
