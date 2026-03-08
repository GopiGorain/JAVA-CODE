package bank;

public class Generics {

    public static <T> void printArray(T a[])
    {
        for (int i=0;i<a.length;i++) {
            System.out.print(a[i] +" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Integer a[]={1,2,3,5,6,7};
        String b[]={"gopi","bappi","Krishna","Sayam"};
        Double d[]={11.2,3.4,64.4,0.43};
        printArray(a);
        printArray(b);
        printArray(d);

    }
}
