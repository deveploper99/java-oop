package org.rtxrassel;

public class EmployeManagment {
    private String name;
    private String position;
    private int selary;
    private float startTime;
    private float endTime;


    public void employeInfo(String name,String position,int selary,float startTime,float endTime){
        this.name =name;
        this.position = position;
        this.selary = selary;
        this.startTime = startTime;
        this.endTime = endTime;
    }


    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public int getSelary() {
        return selary;
    }

    public float getStartTime() {
        return startTime;
    }

    public float getEndTime() {
        return endTime;
    }
}
