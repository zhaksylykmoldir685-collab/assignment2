package model;

public abstract class Human {

    protected String name;
    protected int age;
    protected boolean isAlive;

    public Human(){}

    public Human(String name, int age, boolean isAlive){
        this.name=name;
        this.age=age;
        this.isAlive=isAlive;
    }

    public abstract void introduce();

    public void showStatus(){
        System.out.println("Name: " + name + " Age: " + age + " Alive:" + isAlive);
    }








    public int getAge() {
        return age;
    }
    public String getName(){
        return name;
    }
    public boolean isAlive(){
        return isAlive;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    public String whoIam(){
        return "I am a human";
    }

    public String amIpretty(){
        return "Yes, you are pretty!";
    }
}

