package bank;
class Account
{

    //access modifier  //instance variable
    public String name;
    protected String email;
    private String password;
 

    //getters and setters

    //getters
    public String getPassword()
    {
        return this.password;
    }
    //setters
    public void setPassword(String pass)
    {
        this.password=pass;
    }

}
public class Bank
{
    public static void main(String[] args)
    {
        Account account1=new Account();
        account1.name="Gopi";
        account1.email="gopigorain@222gmail.com";
       
        account1.setPassword("abcd");
        System.out.println(account1.getPassword());
    }
}