package oop;
public class Teacher {

   public String name, gender, phone;

   void SetInfo(String s1,String s2,String s3)
   {
      name = s1;
      gender = s2;
      phone = s3;
   }

   void Displayinfo()
   {
        System.out.println("Name : " + name);
        System.out.println("Gender : " + gender);
        System.out.println("Phone : " + phone);
        
        System.out.println("\n\n");
   }

}