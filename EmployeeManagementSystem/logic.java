package EmployeeManagementSystem;

import java.util.Iterator;
import java.util.ArrayList;

public class logic {
    private ArrayList<Employee>employee=new ArrayList<>();


    public void addemployee(Employee employees){
        employee.add(employees);
        System.out.println("Employee added successfully");
    }

    public void vieweployee(){
        if (employee.isEmpty()) {
            System.out.println("Student not found");
        }

        for(Employee e:employee){
            e.display();
        }
    }
    
    public void searchbyid(int id){
            for(Employee e:employee){
                if (e.getId()==id) {
                    e.display();
                    return;
                }
            }
            System.out.println("Employee not found");
        }


    public void searchbyname(String name){
        boolean found=false;

        for(Employee e: employee){
            if (e.getname().equalsIgnoreCase(name)) {
                e.display();
                found=true;
            }
        }

        if (!found) {
            System.out.println("Employee not found");
        }
    }

    public void updateemployee(int id,String newname,int newage){
        for(Employee e:employee){
            if (e.getId()==id) {
                e.setname(newname);
                e.setage(newage);
                System.out.println("EMployee Updated");
                return;
            }
        }
         System.out.println("Employee not found");
    }

    public void deleteemployee(int id){
        // for(int i = 0; i < employee.size(); i++){
        //     if(employee.get(i).getId() == id){
        //         employee.remove(i);
        //         System.out.println("Employee deleted");
        //         return;
        //     }

        Iterator<Employee>itr=employee.iterator();
        while (itr.hasNext()) {
            Employee e=itr.next();

            if (e.getId()==id) {
                itr.remove();
                System.err.println("Employee removed");
                return;
            }
        }
              System.out.println("Employee not found");
   }
                
             
}
        
    


