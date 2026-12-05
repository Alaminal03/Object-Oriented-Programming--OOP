package overloading_constructor;

public class SecondStep {
    String name, gender, phone;

    SecondStep() {
        System.err.println("No Value");
    }
    
    SecondStep(String s1,String s2)
    {
        name = s1;
        gender = s2;

    }


    SecondStep(String s1, String s2, String s3) {

        name = s1;
        gender = s2;
        phone = s3;

    }
    
    void DisplayInfo() {
        
        System.out.println("Name = " + name);
        System.out.println("Gender = " + gender);
        System.out.println("Phone = " + phone);

        System.err.println("\n\n");
    }
    
}
