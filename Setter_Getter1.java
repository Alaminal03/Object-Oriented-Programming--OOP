package Setter_Getter;

public class Setter_Getter1 {
    public static void main(String[] args) {
        
        Setter_Getter2 sg1 = new Setter_Getter2();

        sg1.setName("Al Amin");
        sg1.setAge(22);
        String ans = sg1.getName();
        int val = sg1.getAge();
        System.out.println("Name = " + ans);
        System.out.println("Age = " + val);

        


        //sg1.Didsplay();

    }
    
}
