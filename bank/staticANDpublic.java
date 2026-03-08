package bank;
//Difference betwwen Static and public
public class staticANDpublic {
    static void myStaticMethod(){
        System.out.println("Static method can be called without creating an object.");
    }
    public void myPublicMethod(){
        System.out.println("public mehod can only called by creating an object.");
    }
    public static void main(String[] args) {
        myStaticMethod();

        System.out.println();

        staticANDpublic obj=new staticANDpublic();
        obj.myPublicMethod();
    }
}
