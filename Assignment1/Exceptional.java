package Assignment1;

public class Exceptional {
    public static void main(String[] args) {
        String arr[]={"red","blue"};

        try{
            arr[2]="black";
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Error");
            System.out.println(e);
        }
        catch()
        {
            
        }
    }
}
