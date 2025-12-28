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


}

