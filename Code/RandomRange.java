public class RandomRange {
    public static void main(String[] args) {
        int n=(int )(Math.random()*6)+1;   //+1 starting range otherwise code will start from zero.
   int m=(int )(Math.random()*6)+1;
   int sum=n+m;
    System.out.println(sum);
    }
}
