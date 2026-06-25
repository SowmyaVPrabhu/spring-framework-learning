package org.example;


public class Dev {

    public Computer comp;
    //public Laptop lap;

    int age;
    public Dev(){
        System.out.println("Dev Constructor");
    }



//    public Dev(Laptop lap) {
//        this.lap = lap;
//        System.out.println("parameterized constructor");
//    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

//    public Laptop getLap() {
//        return lap;
//    }
//
//    public void setLap(Laptop lap) {
//        this.lap = lap;
//    }


    public Computer getComp() {
        return comp;
    }

    public void setComp(Computer comp) {
        this.comp = comp;
    }

    public void build(){
        System.out.println("Building");
        comp.compile();
    }
}
