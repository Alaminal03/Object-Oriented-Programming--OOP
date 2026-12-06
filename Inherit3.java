package Inheritence2;

public class Inherit3 extends Inherit2{

   private String qualification;

   public void setQualification(String qualification) {
       this.qualification = qualification;
   }
   
    public String getQualification() {
        return qualification;
   }

   void DisplayInfo() {
    System.out.println("Name = " + getName());
    System.out.println("Age = " + getAge());
    System.out.println("Qualification = " + getQualification());

   }
}
