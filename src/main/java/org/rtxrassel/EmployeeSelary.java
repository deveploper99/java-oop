package org.rtxrassel;

public class EmployeeSelary {
    String name;
    String position;
    float selary;

    public EmployeeSelary(String name, String position,float selary){
        this.name = name;
        this.position = position;
        this.selary = selary;
    }

//    public EmployeeSelary(String name, String position,float selary,float absent){
//        this.name = name;
//        this.position = position;
//        this.selary = selary-(absent*500);
//    }
//
//
//    public EmployeeSelary(String name, String position,float selary,int bonus){
//        this.name = name;
//        this.position = position;
//        this.selary = selary+(bonus*500);
//    }

    public void getAbsent(int day){
        selary = selary-(day*500);
    }

    public void getBonus(float bunus){
        selary +=bunus;
    }

    public String getname(){
        return name;
    }

    public String getPosition(){
        return position;
    }

    public float getSelary(){
        return selary;
    }
}
