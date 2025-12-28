package client;

import model.*;
import model.Student;

public class Main {
    public static void main(String[] args) {

        Student st1 = new Student("Ali", 18, true, "MT",4.0f);

        Human st2 = new Student("Aru", 17, true, "MT",2.5f);

        IStudy emp1 = new Employee("Salem", 25, true, "desinging",600000.144f);

        Employee emp2 = new Employee("Misha", 24, false, "programming", 31145.12f);


        st1.introduce();
        st1.attendClasses();
        st1.doHomework();
        st1.showStudentID();

        st2.introduce();
        st2.showStatus();

        emp1.attendClasses();
        emp1.doHomework();

        emp2.goTobreak();
        emp2.talkWithboss();
        emp2.introduce();
        emp2.showStatus();
    }
}
