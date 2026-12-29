package inheritance3;

public class demo4 extends demo5 {

    private String Qualification;

    public String getQualification()
    {
        return Qualification;
    }

    public void setQualification(String Qualification)
    {
        this.Qualification = Qualification;
    }


    void DisplayInfo()
    {
        System.out.println("Name = " + getName());
        System.out.println("Value = " + getValue());
        System.out.println("Qualification = " + Qualification);
    }
    
}
