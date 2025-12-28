package model;

public class Employee extends Human implements IStudy, IWork {

    private String position;
    private float salary;

    public Employee(){}

    public Employee(String name, int age, boolean isAlive, String position, float salary){
        super(name, age, isAlive);
        this.position=position;
        this.salary=salary;
    }

    @Override
    public void attendClasses() {
        System.out.println(name + " ia attending in class");
    }

    @Override
    public void doHomework() {
        System.out.println(name + " is doing homework");
    }

    @Override
    public void goTobreak() {
        System.out.println(name + " from " + position + " go to break");
    }

    @Override
    public void talkWithboss() {
        System.out.println(name + " are talking with boss");
    }

    @Override
    public void introduce() {
        System.out.println("My name is " + name + " from " + position);
    }






    public String getPosition(){
        return position;
    }
    public float getSalary(){
        return salary;
    }


    public void setPosition(String position) {
        this.position = position;
    }
    public void setSalary(float salary) {
        this.salary = salary;
    }

    @Override
    public String whoIam(){
        return "I am an employee";
    }
}
