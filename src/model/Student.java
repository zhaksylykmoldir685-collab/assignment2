package model;

public class Student extends Human implements IStudy{

    private String major;
    private float gpa;

    public static String myUniversity="My uni is AITU";
    public final String Student_ID = "MT-2507";

    public Student(){}

    public Student(String name, int age, boolean isAlive, String major, float gpa){
        super(name, age, isAlive);
        this.major=major;
        this.gpa=gpa;
    }

    @Override
    public void attendClasses() {
        System.out.println(name + " is attending classes");
    }

    @Override
    public void doHomework() {
        System.out.println(name + " is doing homework");
    }

    @Override
    public void introduce() {
        System.out.println("I am student " + name + " from " + major);
    }

    public final void showStudentID() { // final method
        System.out.println("Student ID:" + Student_ID);
    }




    public String getMajor(){
        return major;
    }
    public float getGpa(){
        return gpa;
    }


    public void setMajor(String major) {
        this.major = major;
    }
    public void setGpa(float gpa) {
        this.gpa = gpa;
    }

    @Override
    public String whoIam(){
        return "I am a student";
    }
}