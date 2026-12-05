package Static_Variable;

public class Student {

    String name;
    int id;
    static String university = "EU";

    public Student(String s1, int n) {
        name = s1;
        id = n;
    }

    void DisplayInfo()
    {
        System.err.println("Name = " + name);
        System.err.println("ID = " + id);
        System.err.println("University = " + university);

        System.err.println("\n");
    }

    
    
}
