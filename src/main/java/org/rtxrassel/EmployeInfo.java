package org.rtxrassel;

public class EmployeInfo {
   private String name;
   private String position;
   private int selary;


   public void setName(String name,String position,int selary){
       this.name = name;                  // setter
       this.position = position;
       this.selary = selary;
   }

   public String getName(){
       System.out.println("Employe Name: "+name);
       return this.name;                 //getter
    }


    public String getPosition(){
        System.out.println("Employe Position: "+position);
        return this.position;                 //getter
    }


    public int getSelary(){
        System.out.println("Employe Selary: "+selary);
        return this.selary;                 //getter
    }





}
