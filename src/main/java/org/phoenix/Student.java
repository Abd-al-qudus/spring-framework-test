package org.phoenix;

//import org.springframework.stereotype.Component;

//@Component("studentBean")
public class Student {

    private int level;
    private Computer computer;

    public Student(int level){
        this.level = level;
    }

    public Computer getComputer() {
        return computer;
    }

    public void setComputer(Computer computer) {
        this.computer = computer;
    }

    public void setLevel(int level){
        this.level = level;
    }

    public int getLevel(){
        return this.level;
    }

    public void reading(){
        computer.readFromComputer();
        System.out.println("I am reading");
    }

}
