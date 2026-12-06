package Method_Overloading;

public class Method_Overloading2 {
    
    void  add(int a,int b)
    {
        System.out.println(a+b);
    }

    void add(String a,String b)
    {
        System.out.println(a + b);
    }
    
    void add(double a,double b)
    {
        System.err.println(a+b);
    }
}
