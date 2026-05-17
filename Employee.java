package EmployeeManagementSystem;

public class Employee {
    private int id;
    private String name;
    private int age;


    public Employee(int id,String name,int age){
        this.id=id;
        this.name=name;
        this.age=age;
    }

    public int getId(){
        return id;
    }

    public String getname(){
        return name;
    }

    public void setname(String name){
        this.name=name;
    }

    public int getage(){
        return age;
    }

      public void setage(int age){
        this.age=age;
    }

    public void display(){
        System.out.println(" id "+id+" name "+name+" age "+age);
    }
}
