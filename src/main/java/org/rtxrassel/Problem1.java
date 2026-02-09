package org.rtxrassel;

public class Problem1 {
    private String name;
    private String address;
    private String position;
    private float selary;


    public Problem1(
            String name,
            String address,
            String position,
            float selary
    ){
        this.name = name;
        this.address = address;
        this.position = position;
        this.selary = selary;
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

    public float getSelary(){
        return selary;
    }

}