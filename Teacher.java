package constractor;

public class Teacher {

    String name, gender, phone;

    public Teacher(String s1, String s2, String s3) {
        name = s1;
        gender = s2;
        phone = s3;
    }
    
    

    void Displayinfo()
    {
        System.out.println("Name = " + name);
        System.out.println("gender = " + gender);
        System.out.println("phone = " + phone);

        System.err.println("\n\n");
    }
}
