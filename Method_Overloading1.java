package Method_Overloading;

public class Method_Overloading1 {
    public static void main(String[] args) {
        
        Method_Overloading2 mth1 = new Method_Overloading2();
        mth1.add(5, 5);

        Method_Overloading2 mth2 = new Method_Overloading2();
        mth2.add("Prince","rock");

        Method_Overloading2 mth3 = new Method_Overloading2();
        mth3.add(5.0, 5.5);
    }
    
}
