package org.rtxrassel;

public class Problem1 {
    private String name;
    private String address;
    private String position;
    private double salary;


    public Problem1(
            String name,
            String address,
            String position,
            double salary
    ){
        this.name = name;
        this.address = address;
        this.position = position;
        this.salary = salary;
    }


    public Problem1(String name, String address, String position, double salary, int absent) {
        this(name, address, position, salary);
        calculateSalary(absent);
    }

    public void calculateSalary(int absent){
        this.salary = this.salary-(absent*500);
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

    public double getSalary(){
        return salary;
    }

}