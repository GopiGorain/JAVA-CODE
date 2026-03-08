package Assignment1;

class Point{
    int x;
    int y;
    
    // Point(int x,int y)
    // {
    //     this.x=x;
    //     this.y=y;
    // }
    int distance=0;
    void setData(int x,int y)
    {
        this.x=x;
        this.y=y;
        distance =this.y-this.x;
    }
    // void distance(int x,int y)
    // {
    //      ans =this.y-this.x;
        
    // }
    void display()
    {
        System.out.println(this.x+" "+this.y);
        System.out.println(distance);
    }
}

public class ExamPoint {
    public static void main(String[] args) {
        Point p=new Point();
        p.setData(10,20);
        p.display();
    }

}
