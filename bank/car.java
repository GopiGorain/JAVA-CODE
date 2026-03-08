package bank;

public class car {
    public void fullThrottle()
    {
        System.out.println("Car is moving super fast:");
    }
    public void speed(int maxSpeed)
    {
        System.out.println("MaxSpeed is "+maxSpeed);
    }
    public static void main(String[] args) {
        car myCar=new car(); //creat object myCar

        myCar.fullThrottle(); //call fullThrottle

        myCar.speed(200); //call speed
    }
}
