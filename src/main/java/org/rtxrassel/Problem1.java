package org.rtxrassel;

public class Problem1 {
    private String name;
    private String address;
    private String position;
    private float salary;


    public Problem1(
            String name,
            String address,
            String position,
            float salary
    ){
        this.name = name;
        this.address = address;
        this.position = position;
        this.salary = salary;
    }


    public Problem1(
            String name,
            String address,
            String position,
            float salary,
            int absent
    ){
        this.name = name;
        this.address = address;
        this.position = position;
        this.salary = salary-(absent*500);

    }


    public String getName(){
        return  name;
    }

    public String getAddress(){
        return address;
    }

    public String getPosition(){
        return position;
    }

    public float getSalary(){
        return salary;
    }

}