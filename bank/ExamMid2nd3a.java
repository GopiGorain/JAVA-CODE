package bank;

class SalesMan{
    int empid;
    String name;
    double sales;

    SalesMan(int empid,String name,double sales)
    {
        this.empid=empid;
        this.name=name;
        this.sales=sales;
    }
    double getCommission(double sales){
        if(sales<500)
        {
            return (2/100*sales);
        }else if(sales<500 && sales <5000){
            return (5/100*sales);
        }else if(sales >5000)
        {
            return 8/100*sales;
        }
        return 0;

    }
    
}
public class ExamMid2nd3a {
    public static void main(String[] args) {
        SalesMan m=new SalesMan(111,"gopi",111.22);
       System.out.println( m.getCommission(555));
    }
}
