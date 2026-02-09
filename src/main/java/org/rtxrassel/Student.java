package org.rtxrassel;

public class Student {
   private String name;
   private int roll;
   private String department;
   private int session;
   private float gpa;

   public Student(String name,int roll,String department,int session,float gpa){

       if (roll<=0)
           throw new IllegalArgumentException("Roll is must be positive");
       if(gpa<=1 || gpa>5.1)
           throw new IllegalArgumentException("Invalid gpa");

       this.name = name;
       this.roll = roll;
       this.department = department;
       this.session = session;
       this.gpa = gpa;
   }


   public String getName(){
       return name;
   }

   public int getRoll(){
       return roll;
   }

   public String getDepartment(){
       return department;
   }

   public int getSession(){
       return session;
   }

   public float getGpa(){
       return gpa;
   }



}
