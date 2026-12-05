package Static_Variable3;

public class Student2 {

    static int count = 0;

    public Student2() {
        count++;
    }

    void DisplayInfo() {
        
        System.err.println("Total Student = " + count);
    }

    
    
}
