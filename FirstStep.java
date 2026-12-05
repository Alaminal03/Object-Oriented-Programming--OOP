package overloading_constructor;

public class FirstStep {
    public static void main(String[] args)
    {
        SecondStep value1 = new SecondStep();
        value1.DisplayInfo();
        SecondStep value2 = new SecondStep("AL AMIN", "MALE");
        value2.DisplayInfo();
        SecondStep value3 = new SecondStep("ALen", "MALE", "090886757");
        value3.DisplayInfo();

    }
    
}
